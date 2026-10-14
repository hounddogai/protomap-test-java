package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionAssignmentCodeLengthRule rule = new SubmissionAssignmentCodeLengthRule(1000);
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
