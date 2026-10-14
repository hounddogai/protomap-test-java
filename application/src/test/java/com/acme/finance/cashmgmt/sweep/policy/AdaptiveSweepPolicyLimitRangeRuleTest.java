package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        AdaptiveSweepPolicyLimitRangeRule rule = new AdaptiveSweepPolicyLimitRangeRule(16, 3600);
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
