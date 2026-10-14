package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SubmissionGroupLabelLengthRule rule = new SubmissionGroupLabelLengthRule(80);
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
