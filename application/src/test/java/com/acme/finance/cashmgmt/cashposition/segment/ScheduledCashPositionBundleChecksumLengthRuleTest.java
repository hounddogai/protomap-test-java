package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ScheduledCashPositionBundleChecksumLengthRule rule = new ScheduledCashPositionBundleChecksumLengthRule(64);
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
