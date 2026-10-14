package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionExceptionRules {
    private CashPositionExceptionRules() {}

    public static CashPositionExceptionValidator defaultCashPositionExceptionValidator() {
        return new CashPositionExceptionValidator(
                new ArrayList<>(List.of(
                        new CashPositionExceptionTenorDaysRangeRule(16, 80),
                        new CashPositionExceptionChannelLengthRule(120),
                        new CashPositionExceptionDiscountRangeRule(9.8, 1471.7),
                        new CashPositionExceptionTitleLengthRule(1000),
                        new CashPositionExceptionAllowedChannelRule(new ArrayList<>()),
                        new CashPositionExceptionBudgetRangeRule(6.3, 491.1))));
    }
}
