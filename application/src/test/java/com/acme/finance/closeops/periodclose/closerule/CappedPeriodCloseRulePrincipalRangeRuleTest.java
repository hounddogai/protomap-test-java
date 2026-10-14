package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CappedPeriodCloseRulePrincipalRangeRule rule = new CappedPeriodCloseRulePrincipalRangeRule(4.9, 422.6);
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("x", "y");
        item.setPrincipal(424.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
