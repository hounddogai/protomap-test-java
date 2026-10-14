package com.acme.finance.leasing.lease.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lease schedules by code. */
public interface LeaseScheduleStore {
    Optional<LeaseSchedule> find(String code);

    void save(LeaseSchedule item);

    boolean remove(String code);

    List<LeaseSchedule> list();
}
