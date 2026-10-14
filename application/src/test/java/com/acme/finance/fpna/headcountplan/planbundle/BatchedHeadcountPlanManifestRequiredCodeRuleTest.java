package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedHeadcountPlanManifestRequiredCodeRule rule = new BatchedHeadcountPlanManifestRequiredCodeRule("batched headcount plan manifest needs an entry");
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
