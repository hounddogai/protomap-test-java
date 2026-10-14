package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionDigestGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PlanVersionDigestGraceDaysRangeRule rule = new PlanVersionDigestGraceDaysRangeRule(64, 86400);
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
