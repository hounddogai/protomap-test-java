package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualManifestCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AccrualManifestCreatedAtRangeRule rule = new AccrualManifestCreatedAtRangeRule(3600, 86400);
        AccrualManifest item = AccrualManifests.newAccrualManifest("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
