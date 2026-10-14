package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPolicyBreachRecordEngines {
    private FallbackPolicyBreachRecordEngines() {}

    public static FallbackPolicyBreachRecordEngine defaultFallbackPolicyBreachRecordEngine() {
        return new FallbackPolicyBreachRecordEngine(
                new ArrayList<>(List.of(
                        new FallbackPolicyBreachRecordSequenceOffsetAdjuster(1.61),
                        new UnitFallbackPolicyBreachRecordAdjuster(
                                new HashMap<>(Map.of("retail", 0.92, "north", 1.28, "central", 1.27))),
                        new PercentFallbackPolicyBreachRecordAdjuster(21.5),
                        new CapFallbackPolicyBreachRecordAdjuster(26281.0),
                        new MinimumFallbackPolicyBreachRecordAdjuster(6.2))),
                new ArrayList<>(),
                2.7,
                97520.2);
    }
}
