package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SubmissionSnapshotRequiredNameRule rule = new SubmissionSnapshotRequiredNameRule("submission snapshot needs a value");
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
