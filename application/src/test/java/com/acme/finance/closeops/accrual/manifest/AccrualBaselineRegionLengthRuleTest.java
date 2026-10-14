package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBaselineRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        AccrualBaselineRegionLengthRule rule = new AccrualBaselineRegionLengthRule(3600);
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
