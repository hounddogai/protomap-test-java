package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled remeasurement overrides by code. */
public interface ScheduledRemeasurementOverrideStore {
    Optional<ScheduledRemeasurementOverride> find(String code);

    void save(ScheduledRemeasurementOverride item);

    boolean remove(String code);

    List<ScheduledRemeasurementOverride> list();
}
