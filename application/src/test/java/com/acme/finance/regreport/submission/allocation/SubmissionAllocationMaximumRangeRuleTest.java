package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionAllocationMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SubmissionAllocationMaximumRangeRule rule = new SubmissionAllocationMaximumRangeRule(6.0, 1415.3);
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("x", "y");
        item.setMaximum(1416.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
