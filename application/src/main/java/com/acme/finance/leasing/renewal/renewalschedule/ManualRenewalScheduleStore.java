package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;
import java.util.Optional;

/** Keeps manual renewal schedules by code. */
public interface ManualRenewalScheduleStore {
    Optional<ManualRenewalSchedule> find(String code);

    void save(ManualRenewalSchedule item);

    boolean remove(String code);

    List<ManualRenewalSchedule> list();
}
