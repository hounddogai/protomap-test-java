package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionAssignmentMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SubmissionAssignmentMaximumRangeRule rule = new SubmissionAssignmentMaximumRangeRule(5.2, 1108.8);
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("x", "y");
        item.setMaximum(1110.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
