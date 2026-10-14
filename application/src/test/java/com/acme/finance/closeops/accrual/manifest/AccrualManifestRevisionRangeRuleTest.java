package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualManifestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AccrualManifestRevisionRangeRule rule = new AccrualManifestRevisionRangeRule(80, 1000);
        AccrualManifest item = AccrualManifests.newAccrualManifest("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
