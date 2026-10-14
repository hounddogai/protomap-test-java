package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseManifestReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        PeriodCloseManifestReviewerLengthRule rule = new PeriodCloseManifestReviewerLengthRule(1000);
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
