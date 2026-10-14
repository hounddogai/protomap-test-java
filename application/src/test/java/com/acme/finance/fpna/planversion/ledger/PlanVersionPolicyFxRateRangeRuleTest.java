package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PlanVersionPolicyFxRateRangeRule rule = new PlanVersionPolicyFxRateRangeRule(1.3, 2916.6);
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("x", "y");
        item.setFxRate(2918.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
