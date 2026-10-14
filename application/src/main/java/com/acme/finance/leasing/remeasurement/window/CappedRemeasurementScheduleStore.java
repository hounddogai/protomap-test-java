package com.acme.finance.leasing.remeasurement.window;

import java.util.List;
import java.util.Optional;

/** Keeps capped remeasurement schedules by code. */
public interface CappedRemeasurementScheduleStore {
    Optional<CappedRemeasurementSchedule> find(String code);

    void save(CappedRemeasurementSchedule item);

    boolean remove(String code);

    List<CappedRemeasurementSchedule> list();
}
