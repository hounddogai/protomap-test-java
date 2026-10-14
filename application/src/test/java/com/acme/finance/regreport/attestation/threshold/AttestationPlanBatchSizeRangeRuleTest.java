package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationPlanBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AttestationPlanBatchSizeRangeRule rule = new AttestationPlanBatchSizeRangeRule(32, 64);
        AttestationPlan item = AttestationPlans.newAttestationPlan("x", "y");
        item.setBatchSize(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
