package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanClaimLabelLengthRule rule = new HeadcountPlanClaimLabelLengthRule(16);
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
