package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAccrualRuleRules {
    private DefaultAccrualRuleRules() {}

    public static DefaultAccrualRuleValidator defaultDefaultAccrualRuleValidator() {
        return new DefaultAccrualRuleValidator(
                new ArrayList<>(List.of(
                        new DefaultAccrualRuleCodeLengthRule(86400),
                        new DefaultAccrualRuleCodePrefixRule("REF"),
                        new DefaultAccrualRuleCeilingRangeRule(2.2, 473.6))));
    }
}
