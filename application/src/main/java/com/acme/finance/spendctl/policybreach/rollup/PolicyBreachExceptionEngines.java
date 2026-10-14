package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachExceptionEngines {
    private PolicyBreachExceptionEngines() {}

    public static PolicyBreachExceptionEngine defaultPolicyBreachExceptionEngine() {
        return new PolicyBreachExceptionEngine(
                new ArrayList<>(List.of(
                        new LabelPolicyBreachExceptionAdjuster(new HashMap<>(Map.of("central", 1.34))),
                        new TieredPolicyBreachExceptionAdjuster(
                                new ArrayList<>(List.of(3527.0, 6142.0, 8734.0, 9730.0)),
                                new ArrayList<>(List.of(0.96, 0.97, 1.04, 1.08))),
                        new CapPolicyBreachExceptionAdjuster(18401.0))),
                new ArrayList<>(),
                2.2,
                27252.1);
    }
}
