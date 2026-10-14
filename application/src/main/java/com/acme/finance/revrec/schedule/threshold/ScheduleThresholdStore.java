package com.acme.finance.revrec.schedule.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps schedule thresholds by code. */
public interface ScheduleThresholdStore {
    Optional<ScheduleThreshold> find(String code);

    void save(ScheduleThreshold item);

    boolean remove(String code);

    List<ScheduleThreshold> list();
}
