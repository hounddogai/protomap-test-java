package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CashPositionRuleLabelLengthRule rule = new CashPositionRuleLabelLengthRule(86400);
        CashPositionRule item = CashPositionRules.newCashPositionRule("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
