package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionProfileRules {
    private CashPositionProfileRules() {}

    public static CashPositionProfileValidator defaultCashPositionProfileValidator() {
        return new CashPositionProfileValidator(
                new ArrayList<>(List.of(
                        new CashPositionProfileCodePrefixRule("REF"),
                        new CashPositionProfilePhoneLengthRule(32),
                        new CashPositionProfileRequiredCodeRule("cash position profile needs this field"))));
    }
}
