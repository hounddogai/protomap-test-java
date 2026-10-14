package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCashPositionRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientCashPositionRuleRequiredTitleRule rule = new LenientCashPositionRuleRequiredTitleRule("lenient cash position rule needs a value");
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
