package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantManifestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CovenantManifestBatchSizeRangeRule rule = new CovenantManifestBatchSizeRangeRule(32, 64);
        CovenantManifest item = CovenantManifests.newCovenantManifest("x", "y");
        item.setBatchSize(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
