package com.qwertycamedy.repository;

import com.qwertycamedy.entity.ERecordStatus;
import com.qwertycamedy.entity.Record;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordRepository extends JpaRepository<Record, Integer> {
    @Modifying
    @Query("update Record set status = :status where id = :id")
    void update(int id, @Param("status") ERecordStatus status);

    List<Record> findAllByOrderByIdAsc();
}
