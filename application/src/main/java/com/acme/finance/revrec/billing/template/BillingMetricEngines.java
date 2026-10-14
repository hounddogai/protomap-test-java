package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingMetricEngines {
    private BillingMetricEngines() {}

    public static BillingMetricEngine defaultBillingMetricEngine() {
        return new BillingMetricEngine(
                new ArrayList<>(List.of(
                        new PercentBillingMetricAdjuster(-5.5),
                        new CapBillingMetricAdjuster(46831.0),
                        new SegmentBillingMetricAdjuster(new HashMap<>(Map.of("retail", 1.06, "north", 1.22, "online", 0.91))))),
                new ArrayList<>(),
                2.8,
                53347.0);
    }
}
