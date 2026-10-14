package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCashPositionDraftRules {
    private WeightedCashPositionDraftRules() {}

    public static WeightedCashPositionDraftValidator defaultWeightedCashPositionDraftValidator() {
        return new WeightedCashPositionDraftValidator(
                new ArrayList<>(List.of(
                        new WeightedCashPositionDraftGraceDaysRangeRule(80, 1000),
                        new WeightedCashPositionDraftAllowedNameRule(new ArrayList<>()),
                        new WeightedCashPositionDraftCostRangeRule(0.1, 2308.8),
                        new WeightedCashPositionDraftRequiredNameRule("weighted cash position draft needs this field"))));
    }
}
