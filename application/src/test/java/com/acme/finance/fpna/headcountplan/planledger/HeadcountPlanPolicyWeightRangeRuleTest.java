package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        HeadcountPlanPolicyWeightRangeRule rule = new HeadcountPlanPolicyWeightRangeRule(9.7, 1107.8);
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("x", "y");
        item.setWeight(1109.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
