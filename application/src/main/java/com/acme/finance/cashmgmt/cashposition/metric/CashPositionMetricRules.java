package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionMetricRules {
    private CashPositionMetricRules() {}

    public static CashPositionMetricValidator defaultCashPositionMetricValidator() {
        return new CashPositionMetricValidator(
                new ArrayList<>(List.of(
                        new CashPositionMetricCodeLengthRule(1000),
                        new CashPositionMetricRequiredCodeRule("cash position metric needs a value"),
                        new CashPositionMetricAllowedTitleRule(new ArrayList<>()))));
    }
}
