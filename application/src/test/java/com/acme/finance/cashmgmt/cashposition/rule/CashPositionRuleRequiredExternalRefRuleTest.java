package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRuleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CashPositionRuleRequiredExternalRefRule rule = new CashPositionRuleRequiredExternalRefRule("cash position rule needs this field");
        CashPositionRule item = CashPositionRules.newCashPositionRule("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
