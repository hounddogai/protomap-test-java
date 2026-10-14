package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SubmissionAllocationCountryLengthRule rule = new SubmissionAllocationCountryLengthRule(255);
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
