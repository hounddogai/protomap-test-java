package com.acme.finance.leasing.renewal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps renewal schedules by code. */
public interface RenewalScheduleStore {
    Optional<RenewalSchedule> find(String code);

    void save(RenewalSchedule item);

    boolean remove(String code);

    List<RenewalSchedule> list();
}
