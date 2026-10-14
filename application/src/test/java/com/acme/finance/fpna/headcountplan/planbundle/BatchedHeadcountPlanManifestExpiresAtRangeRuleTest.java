package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        BatchedHeadcountPlanManifestExpiresAtRangeRule rule = new BatchedHeadcountPlanManifestExpiresAtRangeRule(16, 120);
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("x", "y");
        item.setExpiresAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
