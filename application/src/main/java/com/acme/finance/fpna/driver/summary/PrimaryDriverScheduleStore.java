package com.acme.finance.fpna.driver.summary;

import java.util.List;
import java.util.Optional;

/** Keeps primary driver schedules by code. */
public interface PrimaryDriverScheduleStore {
    Optional<PrimaryDriverSchedule> find(String code);

    void save(PrimaryDriverSchedule item);

    boolean remove(String code);

    List<PrimaryDriverSchedule> list();
}
