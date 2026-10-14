package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledBillingCheckpointLimitRangeRule rule = new ScheduledBillingCheckpointLimitRangeRule(16, 120);
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
