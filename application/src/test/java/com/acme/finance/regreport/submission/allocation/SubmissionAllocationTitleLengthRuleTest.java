package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionAllocationTitleLengthRule rule = new SubmissionAllocationTitleLengthRule(120);
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
