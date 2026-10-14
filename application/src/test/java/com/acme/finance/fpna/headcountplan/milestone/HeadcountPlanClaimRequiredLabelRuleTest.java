package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        HeadcountPlanClaimRequiredLabelRule rule = new HeadcountPlanClaimRequiredLabelRule("headcount plan claim needs this field");
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
