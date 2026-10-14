package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledStatutoryReturnEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledStatutoryReturnEstimateRequiredTitleRule rule = new ScheduledStatutoryReturnEstimateRequiredTitleRule(
                "scheduled statutory return estimate needs a value");
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
