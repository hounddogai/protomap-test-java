package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAccrualRuleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        DefaultAccrualRuleCeilingRangeRule rule = new DefaultAccrualRuleCeilingRangeRule(1.6, 710.4);
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("x", "y");
        item.setCeiling(711.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
