package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BillingThresholdRequiredNameRule rule = new BillingThresholdRequiredNameRule("billing threshold needs a value");
        BillingThreshold item = BillingThresholds.newBillingThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
