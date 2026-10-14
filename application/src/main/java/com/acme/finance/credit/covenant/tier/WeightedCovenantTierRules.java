package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCovenantTierRules {
    private WeightedCovenantTierRules() {}

    public static WeightedCovenantTierValidator defaultWeightedCovenantTierValidator() {
        return new WeightedCovenantTierValidator(
                new ArrayList<>(List.of(
                        new WeightedCovenantTierAllowedOwnerIdRule(new ArrayList<>(List.of("default"))),
                        new WeightedCovenantTierRequiredOwnerIdRule("weighted covenant tier needs this field"),
                        new WeightedCovenantTierRequiredCodeRule("weighted covenant tier needs an entry"),
                        new WeightedCovenantTierCodePrefixRule("OPS"),
                        new WeightedCovenantTierRequiredLabelRule("weighted covenant tier needs this field"),
                        new WeightedCovenantTierLabelLengthRule(64))));
    }
}
