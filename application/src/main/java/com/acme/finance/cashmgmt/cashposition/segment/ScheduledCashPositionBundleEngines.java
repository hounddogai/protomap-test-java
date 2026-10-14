package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCashPositionBundleEngines {
    private ScheduledCashPositionBundleEngines() {}

    public static ScheduledCashPositionBundleEngine defaultScheduledCashPositionBundleEngine() {
        return new ScheduledCashPositionBundleEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledCashPositionBundleAdjuster(0.05),
                        new CategoryScheduledCashPositionBundleAdjuster(new HashMap<>(Map.of("south", 0.78, "online", 0.88))),
                        new MinimumScheduledCashPositionBundleAdjuster(20.7),
                        new CapScheduledCashPositionBundleAdjuster(38665.0),
                        new PercentScheduledCashPositionBundleAdjuster(-22.1),
                        new ScheduledCashPositionBundleQuantityOffsetAdjuster(1.47))),
                new ArrayList<>(),
                4.3,
                45860.1);
    }
}
