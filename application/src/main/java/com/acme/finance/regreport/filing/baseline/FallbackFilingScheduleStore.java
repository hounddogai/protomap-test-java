package com.acme.finance.regreport.filing.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps fallback filing schedules by code. */
public interface FallbackFilingScheduleStore {
    Optional<FallbackFilingSchedule> find(String code);

    void save(FallbackFilingSchedule item);

    boolean remove(String code);

    List<FallbackFilingSchedule> list();
}
