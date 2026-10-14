package com.acme.finance.leasing.renewal.summary;

import java.util.List;
import java.util.Optional;

/** Keeps batched renewal schedules by code. */
public interface BatchedRenewalScheduleStore {
    Optional<BatchedRenewalSchedule> find(String code);

    void save(BatchedRenewalSchedule item);

    boolean remove(String code);

    List<BatchedRenewalSchedule> list();
}
