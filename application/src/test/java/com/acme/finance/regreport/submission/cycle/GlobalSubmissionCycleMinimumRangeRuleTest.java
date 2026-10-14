package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        GlobalSubmissionCycleMinimumRangeRule rule = new GlobalSubmissionCycleMinimumRangeRule(6.6, 4559.7);
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("x", "y");
        item.setMinimum(4561.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
