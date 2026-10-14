package com.acme.finance.leasing.lease.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps global lease schedules by code. */
public interface GlobalLeaseScheduleStore {
    Optional<GlobalLeaseSchedule> find(String code);

    void save(GlobalLeaseSchedule item);

    boolean remove(String code);

    List<GlobalLeaseSchedule> list();
}
