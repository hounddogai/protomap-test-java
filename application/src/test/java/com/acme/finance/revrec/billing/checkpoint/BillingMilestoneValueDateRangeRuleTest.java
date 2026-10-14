package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingMilestoneValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BillingMilestoneValueDateRangeRule rule = new BillingMilestoneValueDateRangeRule(32, 32);
        BillingMilestone item = BillingMilestones.newBillingMilestone("x", "y");
        item.setValueDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
