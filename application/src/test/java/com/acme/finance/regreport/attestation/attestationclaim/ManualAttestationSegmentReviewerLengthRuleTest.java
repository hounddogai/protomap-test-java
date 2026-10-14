package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        ManualAttestationSegmentReviewerLengthRule rule = new ManualAttestationSegmentReviewerLengthRule(255);
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("x", "y");
        item.setReviewer("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
