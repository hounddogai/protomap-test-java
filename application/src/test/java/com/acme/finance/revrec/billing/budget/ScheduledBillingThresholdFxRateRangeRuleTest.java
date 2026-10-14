package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ScheduledBillingThresholdFxRateRangeRule rule = new ScheduledBillingThresholdFxRateRangeRule(3.2, 4667.5);
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("x", "y");
        item.setFxRate(4669.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
