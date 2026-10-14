package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CashPositionRuleRequiredLabelRule rule = new CashPositionRuleRequiredLabelRule("cash position rule needs this field");
        CashPositionRule item = CashPositionRules.newCashPositionRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
