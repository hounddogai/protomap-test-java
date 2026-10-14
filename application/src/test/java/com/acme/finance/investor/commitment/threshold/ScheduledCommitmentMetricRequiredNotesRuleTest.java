package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ScheduledCommitmentMetricRequiredNotesRule rule = new ScheduledCommitmentMetricRequiredNotesRule("scheduled commitment metric needs a value");
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
