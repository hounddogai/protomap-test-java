package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitMetricRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        SpendLimitMetricRequiredNotesRule rule = new SpendLimitMetricRequiredNotesRule("spend limit metric needs a value");
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
