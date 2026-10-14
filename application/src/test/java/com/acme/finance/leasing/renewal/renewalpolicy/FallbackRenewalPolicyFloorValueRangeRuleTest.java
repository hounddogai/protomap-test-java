package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FallbackRenewalPolicyFloorValueRangeRule rule = new FallbackRenewalPolicyFloorValueRangeRule(1.7, 1229.3);
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("x", "y");
        item.setFloorValue(1230.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
