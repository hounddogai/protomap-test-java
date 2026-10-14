package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavPolicyExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        StrictNavPolicyExposureRangeRule rule = new StrictNavPolicyExposureRangeRule(2.0, 4980.6);
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("x", "y");
        item.setExposure(4982.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
