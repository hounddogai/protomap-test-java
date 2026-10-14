package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSnapshotRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        SubmissionSnapshotRequiredCountryRule rule = new SubmissionSnapshotRequiredCountryRule("submission snapshot needs an entry");
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
