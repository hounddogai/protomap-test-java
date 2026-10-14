package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingMappingRequiredCodeRule rule = new BillingMappingRequiredCodeRule("billing mapping needs an entry");
        BillingMapping item = BillingMappings.newBillingMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
