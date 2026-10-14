package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SubmissionExceptionRequiredTitleRule rule = new SubmissionExceptionRequiredTitleRule("submission exception needs a value");
        SubmissionException item = SubmissionExceptions.newSubmissionException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
