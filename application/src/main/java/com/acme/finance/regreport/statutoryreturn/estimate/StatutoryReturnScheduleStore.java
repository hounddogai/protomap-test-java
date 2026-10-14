package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return schedules by code. */
public interface StatutoryReturnScheduleStore {
    Optional<StatutoryReturnSchedule> find(String code);

    void save(StatutoryReturnSchedule item);

    boolean remove(String code);

    List<StatutoryReturnSchedule> list();
}
