package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachRecordEngines {
    private PolicyBreachRecordEngines() {}

    public static PolicyBreachRecordEngine defaultPolicyBreachRecordEngine() {
        return new PolicyBreachRecordEngine(
                new ArrayList<>(List.of(
                        new PolicyBreachRecordCeilingOffsetAdjuster(1.63),
                        new TieredPolicyBreachRecordAdjuster(
                                new ArrayList<>(List.of(1694.0, 3313.0, 5770.0, 6537.0)),
                                new ArrayList<>(List.of(1.08, 0.91, 1.12, 0.8))),
                        new MinimumPolicyBreachRecordAdjuster(45.6),
                        new CapPolicyBreachRecordAdjuster(8871.0),
                        new PercentPolicyBreachRecordAdjuster(19.5),
                        new RoundingPolicyBreachRecordAdjuster(0.25))),
                new ArrayList<>(),
                3.0,
                65950.9);
    }
}
