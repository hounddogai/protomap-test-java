package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ScheduledCashPositionBundleRequiredChecksumRule rule = new ScheduledCashPositionBundleRequiredChecksumRule("scheduled cash position bundle needs this field");
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
