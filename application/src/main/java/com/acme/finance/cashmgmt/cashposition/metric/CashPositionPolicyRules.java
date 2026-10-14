package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionPolicyRules {
    private CashPositionPolicyRules() {}

    public static CashPositionPolicyValidator defaultCashPositionPolicyValidator() {
        return new CashPositionPolicyValidator(
                new ArrayList<>(List.of(
                        new CashPositionPolicyLocaleLengthRule(86400),
                        new CashPositionPolicyArchivedGuardRule(9.3),
                        new CashPositionPolicyRequiredCodeRule("cash position policy needs a value"))));
    }
}
