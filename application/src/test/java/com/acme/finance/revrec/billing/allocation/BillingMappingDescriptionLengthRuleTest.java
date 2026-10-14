package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingMappingDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        BillingMappingDescriptionLengthRule rule = new BillingMappingDescriptionLengthRule(120);
        BillingMapping item = BillingMappings.newBillingMapping("x", "y");
        item.setDescription("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
