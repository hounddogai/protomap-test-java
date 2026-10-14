package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionVarianceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        SubmissionVarianceCeilingRangeRule rule = new SubmissionVarianceCeilingRangeRule(7.8, 4015.6);
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("x", "y");
        item.setCeiling(4017.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
