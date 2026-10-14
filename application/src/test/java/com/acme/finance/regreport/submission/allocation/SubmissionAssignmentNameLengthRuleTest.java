package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SubmissionAssignmentNameLengthRule rule = new SubmissionAssignmentNameLengthRule(1000);
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
