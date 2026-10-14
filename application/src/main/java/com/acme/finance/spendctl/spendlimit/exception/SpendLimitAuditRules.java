package com.acme.finance.spendctl.spendlimit.exception;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAuditRules {
    private SpendLimitAuditRules() {}

    public static SpendLimitAuditValidator defaultSpendLimitAuditValidator() {
        return new SpendLimitAuditValidator(
                new ArrayList<>(List.of(
                        new SpendLimitAuditStartsAtRangeRule(64, 255),
                        new SpendLimitAuditRequiredTimezoneRule("spend limit audit needs this field"),
                        new SpendLimitAuditCodePrefixRule("Q"))));
    }
}
