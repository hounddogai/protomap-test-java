package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PlanVersionPolicyFloorValueRangeRule rule = new PlanVersionPolicyFloorValueRangeRule(3.4, 2750.0);
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("x", "y");
        item.setFloorValue(2751.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
