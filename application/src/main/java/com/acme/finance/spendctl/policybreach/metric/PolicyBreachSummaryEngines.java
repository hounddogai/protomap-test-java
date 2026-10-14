package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachSummaryEngines {
    private PolicyBreachSummaryEngines() {}

    public static PolicyBreachSummaryEngine defaultPolicyBreachSummaryEngine() {
        return new PolicyBreachSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentPolicyBreachSummaryAdjuster(-12.9),
                        new TieredPolicyBreachSummaryAdjuster(
                                new ArrayList<>(List.of(2970.0, 4695.0, 5412.0, 5594.0)),
                                new ArrayList<>(List.of(1.17, 0.89, 1.09, 1.15))),
                        new RoundingPolicyBreachSummaryAdjuster(0.25))),
                new ArrayList<>(),
                0.0,
                80934.5);
    }
}
