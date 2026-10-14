package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryHeadcountPlanEstimateCodeLengthRule rule = new PrimaryHeadcountPlanEstimateCodeLengthRule(1000);
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
