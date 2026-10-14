package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionTierRules {
    private CashPositionTierRules() {}

    public static CashPositionTierValidator defaultCashPositionTierValidator() {
        return new CashPositionTierValidator(
                new ArrayList<>(List.of(
                        new CashPositionTierRequiredNameRule("cash position tier needs this field"),
                        new CashPositionTierValueDateRangeRule(64, 80),
                        new CashPositionTierCodePrefixRule("OPS"),
                        new CashPositionTierTitleLengthRule(86400),
                        new CashPositionTierTagsLimitRule(64, new ArrayList<>(List.of("batched"))),
                        new CashPositionTierRequiredCodeRule("cash position tier needs this field"))));
    }
}
