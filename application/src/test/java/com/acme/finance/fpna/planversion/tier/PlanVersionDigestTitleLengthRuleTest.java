package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionDigestTitleLengthRule rule = new PlanVersionDigestTitleLengthRule(255);
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
