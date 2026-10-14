package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        HeadcountPlanPolicyExposureRangeRule rule = new HeadcountPlanPolicyExposureRangeRule(8.3, 2543.8);
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("x", "y");
        item.setExposure(2545.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
