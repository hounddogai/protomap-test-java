package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ScheduledCommitmentMetricRequiredSummaryRule rule = new ScheduledCommitmentMetricRequiredSummaryRule("scheduled commitment metric needs this field");
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
