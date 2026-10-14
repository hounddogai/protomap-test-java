package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedSubmissionCycleTitleLengthRule rule = new WeightedSubmissionCycleTitleLengthRule(255);
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
