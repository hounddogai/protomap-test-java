package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualManifestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AccrualManifestLabelLengthRule rule = new AccrualManifestLabelLengthRule(120);
        AccrualManifest item = AccrualManifests.newAccrualManifest("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
