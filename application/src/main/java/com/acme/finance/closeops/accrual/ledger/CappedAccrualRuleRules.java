package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public final class CappedAccrualRuleRules {
    private CappedAccrualRuleRules() {}

    public static CappedAccrualRuleValidator defaultCappedAccrualRuleValidator() {
        return new CappedAccrualRuleValidator(
                new ArrayList<>(List.of(
                        new CappedAccrualRuleNameLengthRule(32),
                        new CappedAccrualRuleCodePrefixRule("ACM"),
                        new CappedAccrualRuleReviewerLengthRule(255),
                        new CappedAccrualRuleAllowedNameRule(new ArrayList<>()),
                        new CappedAccrualRuleScoreRangeRule(4.8, 233.7))));
    }
}
