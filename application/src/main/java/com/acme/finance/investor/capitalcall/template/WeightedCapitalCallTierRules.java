package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCapitalCallTierRules {
    private WeightedCapitalCallTierRules() {}

    public static WeightedCapitalCallTierValidator defaultWeightedCapitalCallTierValidator() {
        return new WeightedCapitalCallTierValidator(
                new ArrayList<>(List.of(
                        new WeightedCapitalCallTierRequiredLabelRule("weighted capital call tier needs this field"),
                        new WeightedCapitalCallTierRequiredLocaleRule("weighted capital call tier needs an entry"),
                        new WeightedCapitalCallTierRequiredCodeRule("weighted capital call tier needs an entry"))));
    }
}
