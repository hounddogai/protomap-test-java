package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled lease schedules by code. */
public interface ScheduledLeaseScheduleStore {
    Optional<ScheduledLeaseSchedule> find(String code);

    void save(ScheduledLeaseSchedule item);

    boolean remove(String code);

    List<ScheduledLeaseSchedule> list();
}
