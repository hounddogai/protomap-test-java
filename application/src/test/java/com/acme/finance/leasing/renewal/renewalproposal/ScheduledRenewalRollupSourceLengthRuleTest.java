package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ScheduledRenewalRollupSourceLengthRule rule = new ScheduledRenewalRollupSourceLengthRule(86400);
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
