package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionRuleRequiredNameRule rule = new CashPositionRuleRequiredNameRule("cash position rule needs a value");
        CashPositionRule item = CashPositionRules.newCashPositionRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
