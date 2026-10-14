package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionGroupPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PlanVersionGroupPrincipalRangeRule rule = new PlanVersionGroupPrincipalRangeRule(6.5, 343.9);
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("x", "y");
        item.setPrincipal(345.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
