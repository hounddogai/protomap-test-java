package com.acme.finance.regreport.filing.variance;

import java.util.List;
import java.util.Optional;

/** Keeps filing schedules by code. */
public interface FilingScheduleStore {
    Optional<FilingSchedule> find(String code);

    void save(FilingSchedule item);

    boolean remove(String code);

    List<FilingSchedule> list();
}
