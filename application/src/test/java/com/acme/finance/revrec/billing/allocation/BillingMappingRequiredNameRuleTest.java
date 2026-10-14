package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BillingMappingRequiredNameRule rule = new BillingMappingRequiredNameRule("billing mapping needs this field");
        BillingMapping item = BillingMappings.newBillingMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
