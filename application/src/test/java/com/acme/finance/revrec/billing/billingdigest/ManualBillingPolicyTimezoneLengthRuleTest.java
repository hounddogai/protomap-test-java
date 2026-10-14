package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBillingPolicyTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ManualBillingPolicyTimezoneLengthRule rule = new ManualBillingPolicyTimezoneLengthRule(3600);
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("x", "y");
        item.setTimezone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
