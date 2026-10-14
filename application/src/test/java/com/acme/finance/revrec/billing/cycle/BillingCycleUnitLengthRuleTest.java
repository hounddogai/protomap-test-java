package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingCycleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        BillingCycleUnitLengthRule rule = new BillingCycleUnitLengthRule(80);
        BillingCycle item = BillingCycles.newBillingCycle("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
