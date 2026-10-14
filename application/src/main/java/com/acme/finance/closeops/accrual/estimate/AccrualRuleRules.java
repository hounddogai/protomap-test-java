package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualRuleRules {
    private AccrualRuleRules() {}

    public static AccrualRuleValidator defaultAccrualRuleValidator() {
        return new AccrualRuleValidator(
                new ArrayList<>(List.of(
                        new AccrualRuleCodePrefixRule("ACM"),
                        new AccrualRuleTagsLimitRule(32, new ArrayList<>()),
                        new AccrualRuleLedgerCodeLengthRule(32),
                        new AccrualRuleRateRangeRule(6.9, 4618.9),
                        new AccrualRuleDurationMinutesRangeRule(64, 255),
                        new AccrualRuleRequiredCodeRule("accrual rule needs an entry"))));
    }
}
