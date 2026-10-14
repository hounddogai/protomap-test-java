package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        HeadcountPlanClaimChannelLengthRule rule = new HeadcountPlanClaimChannelLengthRule(86400);
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
