package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBaselineRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AccrualBaselineRequiredRegionRule rule = new AccrualBaselineRequiredRegionRule("accrual baseline needs an entry");
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
