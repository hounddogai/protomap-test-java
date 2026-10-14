package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictProvisionThresholdEngines {
    private StrictProvisionThresholdEngines() {}

    public static StrictProvisionThresholdEngine defaultStrictProvisionThresholdEngine() {
        return new StrictProvisionThresholdEngine(
                new ArrayList<>(List.of(
                        new StrictProvisionThresholdBudgetOffsetAdjuster(0.5),
                        new TieredStrictProvisionThresholdAdjuster(
                                new ArrayList<>(List.of(4429.0, 5865.0, 8443.0)),
                                new ArrayList<>(List.of(1.17, 1.05, 0.86))),
                        new UnitStrictProvisionThresholdAdjuster(
                                new HashMap<>(Map.of("north", 0.85, "east", 0.8, "online", 0.92))),
                        new CapStrictProvisionThresholdAdjuster(46852.0),
                        new RoundingStrictProvisionThresholdAdjuster(1.0))),
                new ArrayList<>(),
                2.0,
                4958.7);
    }
}
