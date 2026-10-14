package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictSubmissionExceptionRequiredCodeRule rule = new StrictSubmissionExceptionRequiredCodeRule("strict submission exception needs this field");
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
