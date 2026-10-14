package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionManifestFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        DistributionManifestFiscalPeriodLengthRule rule = new DistributionManifestFiscalPeriodLengthRule(120);
        DistributionManifest item = DistributionManifests.newDistributionManifest("x", "y");
        item.setFiscalPeriod("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
