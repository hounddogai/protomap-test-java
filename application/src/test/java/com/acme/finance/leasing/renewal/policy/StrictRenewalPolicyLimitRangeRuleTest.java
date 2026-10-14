package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictRenewalPolicyLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        StrictRenewalPolicyLimitRangeRule rule = new StrictRenewalPolicyLimitRangeRule(255, 3600);
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
