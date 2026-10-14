package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallManifestCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CapitalCallManifestCeilingRangeRule rule = new CapitalCallManifestCeilingRangeRule(0.9, 3753.9);
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("x", "y");
        item.setCeiling(3755.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
