package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        StrictSubmissionExceptionGlAccountLengthRule rule = new StrictSubmissionExceptionGlAccountLengthRule(3600);
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
