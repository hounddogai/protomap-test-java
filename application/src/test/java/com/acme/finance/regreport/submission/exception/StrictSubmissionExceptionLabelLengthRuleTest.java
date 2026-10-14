package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictSubmissionExceptionLabelLengthRule rule = new StrictSubmissionExceptionLabelLengthRule(80);
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
