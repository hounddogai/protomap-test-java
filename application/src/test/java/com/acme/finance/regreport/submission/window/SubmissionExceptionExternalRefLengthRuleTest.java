package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionExceptionExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        SubmissionExceptionExternalRefLengthRule rule = new SubmissionExceptionExternalRefLengthRule(16);
        SubmissionException item = SubmissionExceptions.newSubmissionException("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
