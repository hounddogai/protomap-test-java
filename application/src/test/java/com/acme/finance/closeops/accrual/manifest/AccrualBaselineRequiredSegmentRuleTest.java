package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBaselineRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        AccrualBaselineRequiredSegmentRule rule = new AccrualBaselineRequiredSegmentRule("accrual baseline needs a value");
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
