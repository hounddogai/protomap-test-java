package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;
import java.util.Optional;

/** Keeps strict renewal schedules by code. */
public interface StrictRenewalScheduleStore {
    Optional<StrictRenewalSchedule> find(String code);

    void save(StrictRenewalSchedule item);

    boolean remove(String code);

    List<StrictRenewalSchedule> list();
}
