package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionAllocationRules {
    private CashPositionAllocationRules() {}

    public static CashPositionAllocationValidator defaultCashPositionAllocationValidator() {
        return new CashPositionAllocationValidator(
                new ArrayList<>(List.of(
                        new CashPositionAllocationRequiredTimezoneRule("cash position allocation needs an entry"),
                        new CashPositionAllocationTimezoneLengthRule(86400),
                        new CashPositionAllocationQuantityRangeRule(64, 80))));
    }
}
