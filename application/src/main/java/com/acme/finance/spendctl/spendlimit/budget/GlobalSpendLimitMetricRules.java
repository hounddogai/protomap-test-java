package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitMetricRules {
    private GlobalSpendLimitMetricRules() {}

    public static GlobalSpendLimitMetricValidator defaultGlobalSpendLimitMetricValidator() {
        return new GlobalSpendLimitMetricValidator(
                new ArrayList<>(List.of(
                        new GlobalSpendLimitMetricAllowedCostCenterRule(new ArrayList<>(List.of("weighted"))),
                        new GlobalSpendLimitMetricLabelLengthRule(80),
                        new GlobalSpendLimitMetricRequiredSourceRule("global spend limit metric needs a value"),
                        new GlobalSpendLimitMetricUpdatedAtRangeRule(120, 3600))));
    }
}
