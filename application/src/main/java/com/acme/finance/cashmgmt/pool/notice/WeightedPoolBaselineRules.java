package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPoolBaselineRules {
    private WeightedPoolBaselineRules() {}

    public static WeightedPoolBaselineValidator defaultWeightedPoolBaselineValidator() {
        return new WeightedPoolBaselineValidator(
                new ArrayList<>(List.of(
                        new WeightedPoolBaselineTitleLengthRule(86400),
                        new WeightedPoolBaselineRequiredLocaleRule("weighted pool baseline needs an entry"),
                        new WeightedPoolBaselineLocaleLengthRule(16),
                        new WeightedPoolBaselineRequiredCodeRule("weighted pool baseline needs an entry"),
                        new WeightedPoolBaselineRequiredTitleRule("weighted pool baseline needs this field"))));
    }
}
