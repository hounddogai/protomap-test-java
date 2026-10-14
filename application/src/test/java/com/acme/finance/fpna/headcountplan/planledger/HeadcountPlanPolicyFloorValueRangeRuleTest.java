package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        HeadcountPlanPolicyFloorValueRangeRule rule = new HeadcountPlanPolicyFloorValueRangeRule(1.5, 3491.8);
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("x", "y");
        item.setFloorValue(3493.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
