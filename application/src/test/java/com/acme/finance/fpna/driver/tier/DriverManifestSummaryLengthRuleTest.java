package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverManifestSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        DriverManifestSummaryLengthRule rule = new DriverManifestSummaryLengthRule(1000);
        DriverManifest item = DriverManifests.newDriverManifest("x", "y");
        item.setSummary("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
