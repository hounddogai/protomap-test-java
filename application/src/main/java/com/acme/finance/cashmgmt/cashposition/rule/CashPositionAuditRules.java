package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionAuditRules {
    private CashPositionAuditRules() {}

    public static CashPositionAuditValidator defaultCashPositionAuditValidator() {
        return new CashPositionAuditValidator(
                new ArrayList<>(List.of(
                        new CashPositionAuditMarginRangeRule(6.6, 3608.8),
                        new CashPositionAuditRequiredPhoneRule("cash position audit needs a value"),
                        new CashPositionAuditRequiredNameRule("cash position audit needs a value"),
                        new CashPositionAuditRequiredCodeRule("cash position audit needs this field"),
                        new CashPositionAuditPhoneLengthRule(1000))));
    }
}
