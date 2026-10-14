package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        StrictSubmissionExceptionRequiredGlAccountRule rule = new StrictSubmissionExceptionRequiredGlAccountRule("strict submission exception needs a value");
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
