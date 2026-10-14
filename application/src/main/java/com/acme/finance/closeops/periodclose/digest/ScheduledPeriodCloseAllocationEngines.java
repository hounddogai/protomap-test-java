package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPeriodCloseAllocationEngines {
    private ScheduledPeriodCloseAllocationEngines() {}

    public static ScheduledPeriodCloseAllocationEngine defaultScheduledPeriodCloseAllocationEngine() {
        return new ScheduledPeriodCloseAllocationEngine(
                new ArrayList<>(List.of(
                        new LabelScheduledPeriodCloseAllocationAdjuster(new HashMap<>(Map.of("online", 0.94, "retail", 0.92))),
                        new CapScheduledPeriodCloseAllocationAdjuster(46952.0),
                        new MinimumScheduledPeriodCloseAllocationAdjuster(38.0))),
                new ArrayList<>(),
                3.7,
                94172.1);
    }
}
