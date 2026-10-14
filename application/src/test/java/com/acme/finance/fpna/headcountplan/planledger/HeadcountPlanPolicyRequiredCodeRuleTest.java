package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanPolicyRequiredCodeRule rule = new HeadcountPlanPolicyRequiredCodeRule("headcount plan policy needs a value");
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
