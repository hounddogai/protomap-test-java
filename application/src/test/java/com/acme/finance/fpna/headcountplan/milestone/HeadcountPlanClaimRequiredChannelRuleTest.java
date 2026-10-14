package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        HeadcountPlanClaimRequiredChannelRule rule = new HeadcountPlanClaimRequiredChannelRule("headcount plan claim needs an entry");
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
