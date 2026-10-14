package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAssignmentRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        BillingAssignmentRequiredPhoneRule rule = new BillingAssignmentRequiredPhoneRule("billing assignment needs this field");
        BillingAssignment item = BillingAssignments.newBillingAssignment("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
