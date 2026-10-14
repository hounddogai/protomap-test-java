package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionWindowRules {
    private CashPositionWindowRules() {}

    public static CashPositionWindowValidator defaultCashPositionWindowValidator() {
        return new CashPositionWindowValidator(
                new ArrayList<>(List.of(
                        new CashPositionWindowCodeLengthRule(64),
                        new CashPositionWindowNameLengthRule(86400),
                        new CashPositionWindowTenorDaysRangeRule(255, 86400),
                        new CashPositionWindowRequiredNameRule("cash position window needs a value"))));
    }
}
