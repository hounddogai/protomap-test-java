package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CashPositionRuleNameLengthRule rule = new CashPositionRuleNameLengthRule(32);
        CashPositionRule item = CashPositionRules.newCashPositionRule("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
