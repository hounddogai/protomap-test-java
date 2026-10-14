package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingCycleEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        BillingCycleEntityCodeLengthRule rule = new BillingCycleEntityCodeLengthRule(86400);
        BillingCycle item = BillingCycles.newBillingCycle("x", "y");
        item.setEntityCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
