package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationProfileRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ReconciliationProfileRequiredReviewerRule rule = new ReconciliationProfileRequiredReviewerRule("reconciliation profile needs this field");
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
