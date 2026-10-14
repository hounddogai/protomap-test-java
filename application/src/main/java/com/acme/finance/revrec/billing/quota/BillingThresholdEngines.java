package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingThresholdEngines {
    private BillingThresholdEngines() {}

    public static BillingThresholdEngine defaultBillingThresholdEngine() {
        return new BillingThresholdEngine(
                new ArrayList<>(List.of(
                        new BillingThresholdAmountOffsetAdjuster(0.49),
                        new RoundingBillingThresholdAdjuster(0.05),
                        new NameBillingThresholdAdjuster(new HashMap<>(Map.of("online", 0.7, "north", 1.1, "west", 0.86))),
                        new MinimumBillingThresholdAdjuster(28.9),
                        new TieredBillingThresholdAdjuster(
                                new ArrayList<>(List.of(7542.0, 8520.0)),
                                new ArrayList<>(List.of(1.14, 1.08))))),
                new ArrayList<>(),
                3.8,
                14762.6);
    }
}
