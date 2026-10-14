package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNavGroupSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CappedNavGroupSegmentLengthRule rule = new CappedNavGroupSegmentLengthRule(64);
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("x", "y");
        item.setSegment("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
