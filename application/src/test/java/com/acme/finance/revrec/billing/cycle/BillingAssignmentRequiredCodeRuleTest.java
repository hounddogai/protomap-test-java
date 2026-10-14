package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingAssignmentRequiredCodeRule rule = new BillingAssignmentRequiredCodeRule("billing assignment needs a value");
        BillingAssignment item = BillingAssignments.newBillingAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
