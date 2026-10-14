package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitForecastRules {
    private SpendLimitForecastRules() {}

    public static SpendLimitForecastValidator defaultSpendLimitForecastValidator() {
        return new SpendLimitForecastValidator(
                new ArrayList<>(List.of(
                        new SpendLimitForecastCodeLengthRule(16),
                        new SpendLimitForecastRequiredLabelRule("spend limit forecast needs this field"),
                        new SpendLimitForecastAllowedCategoryRule(new ArrayList<>(List.of("adaptive", "legacy"))))));
    }
}
