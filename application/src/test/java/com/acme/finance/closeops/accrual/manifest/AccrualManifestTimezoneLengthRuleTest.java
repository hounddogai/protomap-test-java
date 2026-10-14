package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualManifestTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AccrualManifestTimezoneLengthRule rule = new AccrualManifestTimezoneLengthRule(255);
        AccrualManifest item = AccrualManifests.newAccrualManifest("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
