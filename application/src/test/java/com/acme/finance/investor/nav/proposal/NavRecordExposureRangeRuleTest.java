package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavRecordExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        NavRecordExposureRangeRule rule = new NavRecordExposureRangeRule(5.1, 4229.8);
        NavRecord item = NavRecords.newNavRecord("x", "y");
        item.setExposure(4231.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
