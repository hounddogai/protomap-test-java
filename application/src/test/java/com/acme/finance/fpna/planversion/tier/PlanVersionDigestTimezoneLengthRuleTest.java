package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionDigestTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PlanVersionDigestTimezoneLengthRule rule = new PlanVersionDigestTimezoneLengthRule(16);
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
