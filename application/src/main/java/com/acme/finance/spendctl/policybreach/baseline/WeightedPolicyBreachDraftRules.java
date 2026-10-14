package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachDraftRules {
    private WeightedPolicyBreachDraftRules() {}

    public static WeightedPolicyBreachDraftValidator defaultWeightedPolicyBreachDraftValidator() {
        return new WeightedPolicyBreachDraftValidator(
                new ArrayList<>(List.of(
                        new WeightedPolicyBreachDraftRequiredNameRule("weighted policy breach draft needs an entry"),
                        new WeightedPolicyBreachDraftRequiredCodeRule("weighted policy breach draft needs a value"),
                        new WeightedPolicyBreachDraftRequiredSegmentRule("weighted policy breach draft needs a value"))));
    }
}
