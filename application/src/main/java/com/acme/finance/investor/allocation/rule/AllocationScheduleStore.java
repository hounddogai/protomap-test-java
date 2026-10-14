package com.acme.finance.investor.allocation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps allocation schedules by code. */
public interface AllocationScheduleStore {
    Optional<AllocationSchedule> find(String code);

    void save(AllocationSchedule item);

    boolean remove(String code);

    List<AllocationSchedule> list();
}
