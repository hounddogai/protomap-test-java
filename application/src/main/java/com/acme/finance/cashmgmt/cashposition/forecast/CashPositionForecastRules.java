package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionForecastRules {
    private CashPositionForecastRules() {}

    public static CashPositionForecastValidator defaultCashPositionForecastValidator() {
        return new CashPositionForecastValidator(
                new ArrayList<>(List.of(
                        new CashPositionForecastTitleLengthRule(32),
                        new CashPositionForecastRequiredCodeRule("cash position forecast needs a value"),
                        new CashPositionForecastChannelLengthRule(120),
                        new CashPositionForecastReviewerLengthRule(3600))));
    }
}
