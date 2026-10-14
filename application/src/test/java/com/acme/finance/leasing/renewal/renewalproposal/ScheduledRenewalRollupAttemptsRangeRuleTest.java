package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ScheduledRenewalRollupAttemptsRangeRule rule = new ScheduledRenewalRollupAttemptsRangeRule(32, 64);
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("x", "y");
        item.setAttempts(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
