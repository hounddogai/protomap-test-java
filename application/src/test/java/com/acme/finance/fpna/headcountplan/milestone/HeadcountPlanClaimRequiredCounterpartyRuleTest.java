package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        HeadcountPlanClaimRequiredCounterpartyRule rule = new HeadcountPlanClaimRequiredCounterpartyRule("headcount plan claim needs an entry");
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
