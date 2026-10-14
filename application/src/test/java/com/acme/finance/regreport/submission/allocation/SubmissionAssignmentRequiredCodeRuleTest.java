package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionAssignmentRequiredCodeRule rule = new SubmissionAssignmentRequiredCodeRule("submission assignment needs this field");
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
