package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        WeightedSubmissionCycleRateRangeRule rule = new WeightedSubmissionCycleRateRangeRule(7.5, 2491.9);
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("x", "y");
        item.setRate(2493.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
