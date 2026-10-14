package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualBillingPolicyRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ManualBillingPolicyRequiredTimezoneRule rule = new ManualBillingPolicyRequiredTimezoneRule("manual billing policy needs a value");
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
