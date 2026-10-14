package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionAllocationRequiredCodeRule rule = new SubmissionAllocationRequiredCodeRule("submission allocation needs an entry");
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
