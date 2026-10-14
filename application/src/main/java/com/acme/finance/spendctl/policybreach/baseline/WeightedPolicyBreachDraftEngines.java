package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachDraftEngines {
    private WeightedPolicyBreachDraftEngines() {}

    public static WeightedPolicyBreachDraftEngine defaultWeightedPolicyBreachDraftEngine() {
        return new WeightedPolicyBreachDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedPolicyBreachDraftAdjuster(1.0),
                        new PercentWeightedPolicyBreachDraftAdjuster(-14.0),
                        new CapWeightedPolicyBreachDraftAdjuster(27863.0),
                        new MinimumWeightedPolicyBreachDraftAdjuster(40.7))),
                new ArrayList<>(),
                5.0,
                71578.4);
    }
}
