package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CashPositionRulePrincipalRangeRule rule = new CashPositionRulePrincipalRangeRule(4.9, 3152.7);
        CashPositionRule item = CashPositionRules.newCashPositionRule("x", "y");
        item.setPrincipal(3154.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
