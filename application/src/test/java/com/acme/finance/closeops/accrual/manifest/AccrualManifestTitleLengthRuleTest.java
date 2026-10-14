package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AccrualManifestTitleLengthRule rule = new AccrualManifestTitleLengthRule(1000);
        AccrualManifest item = AccrualManifests.newAccrualManifest("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
