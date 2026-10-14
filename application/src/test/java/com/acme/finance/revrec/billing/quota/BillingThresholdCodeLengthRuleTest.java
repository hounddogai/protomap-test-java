package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingThresholdCodeLengthRule rule = new BillingThresholdCodeLengthRule(120);
        BillingThreshold item = BillingThresholds.newBillingThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
