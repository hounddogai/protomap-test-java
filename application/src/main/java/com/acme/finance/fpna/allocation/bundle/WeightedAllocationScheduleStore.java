package com.acme.finance.fpna.allocation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps weighted allocation schedules by code. */
public interface WeightedAllocationScheduleStore {
    Optional<WeightedAllocationSchedule> find(String code);

    void save(WeightedAllocationSchedule item);

    boolean remove(String code);

    List<WeightedAllocationSchedule> list();
}
