package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionRollupRules {
    private CashPositionRollupRules() {}

    public static CashPositionRollupValidator defaultCashPositionRollupValidator() {
        return new CashPositionRollupValidator(
                new ArrayList<>(List.of(
                        new CashPositionRollupRequiredTimezoneRule("cash position rollup needs a value"),
                        new CashPositionRollupCodeLengthRule(80),
                        new CashPositionRollupLimitRangeRule(255, 3600),
                        new CashPositionRollupRequiredLocaleRule("cash position rollup needs an entry"),
                        new CashPositionRollupRequiredNameRule("cash position rollup needs a value"),
                        new CashPositionRollupLocaleLengthRule(64))));
    }
}
