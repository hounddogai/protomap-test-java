package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictSubmissionExceptionRequiredLabelRule rule = new StrictSubmissionExceptionRequiredLabelRule("strict submission exception needs this field");
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
