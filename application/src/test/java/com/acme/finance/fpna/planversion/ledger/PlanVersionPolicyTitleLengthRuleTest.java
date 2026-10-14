package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionPolicyTitleLengthRule rule = new PlanVersionPolicyTitleLengthRule(86400);
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
