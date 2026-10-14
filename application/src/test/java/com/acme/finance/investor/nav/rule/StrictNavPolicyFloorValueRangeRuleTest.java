package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavPolicyFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        StrictNavPolicyFloorValueRangeRule rule = new StrictNavPolicyFloorValueRangeRule(9.8, 842.7);
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("x", "y");
        item.setFloorValue(844.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
