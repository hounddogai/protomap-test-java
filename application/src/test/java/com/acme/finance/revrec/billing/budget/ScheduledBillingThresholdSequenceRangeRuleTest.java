package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ScheduledBillingThresholdSequenceRangeRule rule = new ScheduledBillingThresholdSequenceRangeRule(80, 120);
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
