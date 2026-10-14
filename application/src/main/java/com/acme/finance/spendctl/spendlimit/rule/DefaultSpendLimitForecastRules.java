package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitForecastRules {
    private DefaultSpendLimitForecastRules() {}

    public static DefaultSpendLimitForecastValidator defaultDefaultSpendLimitForecastValidator() {
        return new DefaultSpendLimitForecastValidator(
                new ArrayList<>(List.of(
                        new DefaultSpendLimitForecastRequiredCurrencyRule("default spend limit forecast needs a value"),
                        new DefaultSpendLimitForecastCodePrefixRule("X"),
                        new DefaultSpendLimitForecastCurrencyLengthRule(64))));
    }
}
