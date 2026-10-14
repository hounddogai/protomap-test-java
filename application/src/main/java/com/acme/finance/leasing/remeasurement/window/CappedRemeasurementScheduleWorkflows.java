package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedRemeasurementScheduleWorkflows {
    private CappedRemeasurementScheduleWorkflows() {}

    public static CappedRemeasurementScheduleManager newCappedRemeasurementScheduleManager(CappedRemeasurementScheduleStore store, Clock clock) {
        return new CappedRemeasurementScheduleManager(
                store,
                CappedRemeasurementScheduleRules.defaultCappedRemeasurementScheduleValidator(),
                clock,
                new ArrayList<>(),
                CappedRemeasurementScheduleEngines.defaultCappedRemeasurementScheduleEngine());
    }
}
