package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LenientPolicyBreachAssignmentEngines {
    private LenientPolicyBreachAssignmentEngines() {}

    public static LenientPolicyBreachAssignmentEngine defaultLenientPolicyBreachAssignmentEngine() {
        return new LenientPolicyBreachAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredLenientPolicyBreachAssignmentAdjuster(
                                new ArrayList<>(List.of(2765.0, 9055.0)),
                                new ArrayList<>(List.of(1.0, 1.09))),
                        new LenientPolicyBreachAssignmentCostOffsetAdjuster(1.54),
                        new CapLenientPolicyBreachAssignmentAdjuster(43009.0))),
                new ArrayList<>(),
                1.4,
                50844.6);
    }
}
