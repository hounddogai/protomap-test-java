package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ScheduledCommitmentMetricNotesLengthRule rule = new ScheduledCommitmentMetricNotesLengthRule(255);
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
