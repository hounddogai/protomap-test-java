package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionPolicyRequiredCodeRule rule = new PlanVersionPolicyRequiredCodeRule("plan version policy needs this field");
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
