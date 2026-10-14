package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRemeasurementOverrideEngines {
    private ScheduledRemeasurementOverrideEngines() {}

    public static ScheduledRemeasurementOverrideEngine defaultScheduledRemeasurementOverrideEngine() {
        return new ScheduledRemeasurementOverrideEngine(
                new ArrayList<>(List.of(
                        new ScheduledRemeasurementOverrideAmountOffsetAdjuster(0.24),
                        new CountryScheduledRemeasurementOverrideAdjuster(
                                new HashMap<>(Map.of("retail", 0.98, "central", 0.74, "online", 0.77))),
                        new PercentScheduledRemeasurementOverrideAdjuster(3.0),
                        new MinimumScheduledRemeasurementOverrideAdjuster(3.9))),
                new ArrayList<>(),
                3.8,
                68678.2);
    }
}
