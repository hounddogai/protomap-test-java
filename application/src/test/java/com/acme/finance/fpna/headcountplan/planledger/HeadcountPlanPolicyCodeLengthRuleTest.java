package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanPolicyCodeLengthRule rule = new HeadcountPlanPolicyCodeLengthRule(32);
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
