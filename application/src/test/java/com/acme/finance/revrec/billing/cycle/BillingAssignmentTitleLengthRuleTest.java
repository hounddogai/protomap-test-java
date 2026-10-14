package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BillingAssignmentTitleLengthRule rule = new BillingAssignmentTitleLengthRule(1000);
        BillingAssignment item = BillingAssignments.newBillingAssignment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
