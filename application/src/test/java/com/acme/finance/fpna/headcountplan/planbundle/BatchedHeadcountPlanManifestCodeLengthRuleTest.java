package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedHeadcountPlanManifestCodeLengthRule rule = new BatchedHeadcountPlanManifestCodeLengthRule(64);
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
