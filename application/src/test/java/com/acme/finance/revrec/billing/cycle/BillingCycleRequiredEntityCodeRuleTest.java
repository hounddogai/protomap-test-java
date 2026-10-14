package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingCycleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BillingCycleRequiredEntityCodeRule rule = new BillingCycleRequiredEntityCodeRule("billing cycle needs an entry");
        BillingCycle item = BillingCycles.newBillingCycle("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
