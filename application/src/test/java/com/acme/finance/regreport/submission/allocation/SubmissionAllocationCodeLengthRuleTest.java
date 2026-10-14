package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionAllocationCodeLengthRule rule = new SubmissionAllocationCodeLengthRule(64);
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
