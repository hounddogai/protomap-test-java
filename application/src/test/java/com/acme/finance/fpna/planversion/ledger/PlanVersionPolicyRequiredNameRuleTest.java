package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PlanVersionPolicyRequiredNameRule rule = new PlanVersionPolicyRequiredNameRule("plan version policy needs an entry");
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
