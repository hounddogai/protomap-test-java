package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PlanVersionPolicyRequiredTitleRule rule = new PlanVersionPolicyRequiredTitleRule("plan version policy needs an entry");
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
