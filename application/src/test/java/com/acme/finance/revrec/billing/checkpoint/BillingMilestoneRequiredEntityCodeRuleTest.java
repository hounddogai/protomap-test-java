package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingMilestoneRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BillingMilestoneRequiredEntityCodeRule rule = new BillingMilestoneRequiredEntityCodeRule("billing milestone needs this field");
        BillingMilestone item = BillingMilestones.newBillingMilestone("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
