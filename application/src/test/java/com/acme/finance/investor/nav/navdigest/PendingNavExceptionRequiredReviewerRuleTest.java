package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingNavExceptionRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PendingNavExceptionRequiredReviewerRule rule = new PendingNavExceptionRequiredReviewerRule("pending nav exception needs a value");
        PendingNavException item = PendingNavExceptions.newPendingNavException("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
