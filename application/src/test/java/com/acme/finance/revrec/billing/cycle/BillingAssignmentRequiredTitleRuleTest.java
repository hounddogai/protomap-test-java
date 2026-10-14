package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BillingAssignmentRequiredTitleRule rule = new BillingAssignmentRequiredTitleRule("billing assignment needs this field");
        BillingAssignment item = BillingAssignments.newBillingAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
