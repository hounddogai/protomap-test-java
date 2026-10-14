package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        FallbackRenewalPolicyTimezoneLengthRule rule = new FallbackRenewalPolicyTimezoneLengthRule(86400);
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("x", "y");
        item.setTimezone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
