package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSnapshotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        SubmissionSnapshotSequenceRangeRule rule = new SubmissionSnapshotSequenceRangeRule(80, 120);
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
