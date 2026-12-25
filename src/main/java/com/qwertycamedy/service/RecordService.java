package com.qwertycamedy.service;

import com.qwertycamedy.repository.RecordRepository;
import com.qwertycamedy.entity.ERecordStatus;
import com.qwertycamedy.entity.Record;
import com.qwertycamedy.entity.dto.RecordsContainerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RecordService {
    private final RecordRepository recordRepository;

    @Autowired
    public RecordService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    @Transactional(readOnly = true)
    public RecordsContainerDto findAllRecords(String filterMode) {
        List<Record> records = recordRepository.findAllByOrderByIdAsc();
        int numberOfDone = (int) records.stream()
                .filter(record -> record.getStatus() == ERecordStatus.DONE)
                .count();
        int numberOfActive = (int) records.stream()
                .filter(record -> record.getStatus() == ERecordStatus.ACTIVE)
                .count();

        if (filterMode == null || filterMode.isBlank()) {
            return new RecordsContainerDto(records, numberOfDone, numberOfActive);
        }

        String filterModeInUpperCase = filterMode.toUpperCase();
        List<String> allowedFilterModes = Arrays.stream(ERecordStatus.values())
                .map(Enum::name)
                .toList();

        if (allowedFilterModes.contains(filterModeInUpperCase)) {
            List<Record> filteredRecords = records.stream()
                    .filter(item -> item.getStatus() == ERecordStatus.valueOf(filterModeInUpperCase))
                    .collect(Collectors.toList());

            return new RecordsContainerDto(filteredRecords, numberOfDone, numberOfActive);
        } else {
            return new RecordsContainerDto(records, numberOfDone, numberOfActive);
        }
    }

    public void saveRecord(String title) {
        if (title != null && !title.isBlank()) {
            recordRepository.save(new Record(title));
        }
    }

    public void updateRecordStatus(int id, ERecordStatus newStatus) {
        recordRepository.update(id, newStatus);
    }

    public void removeRecord(int id) {
        recordRepository.deleteById(id);
    }
}
