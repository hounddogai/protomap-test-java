package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAmortizationRecordRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        StrictAmortizationRecordRequiredReviewerRule rule = new StrictAmortizationRecordRequiredReviewerRule("strict amortization record needs an entry");
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
