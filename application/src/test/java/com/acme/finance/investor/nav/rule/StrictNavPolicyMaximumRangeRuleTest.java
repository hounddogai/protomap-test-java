package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavPolicyMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        StrictNavPolicyMaximumRangeRule rule = new StrictNavPolicyMaximumRangeRule(4.5, 3886.1);
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("x", "y");
        item.setMaximum(3887.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
