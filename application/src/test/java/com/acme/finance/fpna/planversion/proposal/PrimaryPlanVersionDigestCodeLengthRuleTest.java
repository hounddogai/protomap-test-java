package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryPlanVersionDigestCodeLengthRule rule = new PrimaryPlanVersionDigestCodeLengthRule(32);
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
