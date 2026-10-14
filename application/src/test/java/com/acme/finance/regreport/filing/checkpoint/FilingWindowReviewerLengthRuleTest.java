package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingWindowReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        FilingWindowReviewerLengthRule rule = new FilingWindowReviewerLengthRule(255);
        FilingWindow item = FilingWindows.newFilingWindow("x", "y");
        item.setReviewer("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
