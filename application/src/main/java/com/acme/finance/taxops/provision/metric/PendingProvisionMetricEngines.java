package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingProvisionMetricEngines {
    private PendingProvisionMetricEngines() {}

    public static PendingProvisionMetricEngine defaultPendingProvisionMetricEngine() {
        return new PendingProvisionMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingProvisionMetricAdjuster(16.9),
                        new NamePendingProvisionMetricAdjuster(new HashMap<>(Map.of("south", 1.13))),
                        new PendingProvisionMetricEndsAtOffsetAdjuster(1.32),
                        new PercentPendingProvisionMetricAdjuster(-23.2))),
                new ArrayList<>(),
                2.8,
                67050.7);
    }
}
