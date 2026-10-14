package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingMappingRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BillingMappingRequiredSourceRule rule = new BillingMappingRequiredSourceRule("billing mapping needs this field");
        BillingMapping item = BillingMappings.newBillingMapping("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
