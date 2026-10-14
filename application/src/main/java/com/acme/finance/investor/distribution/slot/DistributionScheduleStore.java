package com.acme.finance.investor.distribution.slot;

import java.util.List;
import java.util.Optional;

/** Keeps distribution schedules by code. */
public interface DistributionScheduleStore {
    Optional<DistributionSchedule> find(String code);

    void save(DistributionSchedule item);

    boolean remove(String code);

    List<DistributionSchedule> list();
}
