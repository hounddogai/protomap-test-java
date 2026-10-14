package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCashPositionRuleRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        LenientCashPositionRuleRequiredSegmentRule rule = new LenientCashPositionRuleRequiredSegmentRule("lenient cash position rule needs an entry");
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
