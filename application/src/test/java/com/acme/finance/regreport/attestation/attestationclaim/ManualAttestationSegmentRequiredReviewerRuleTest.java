package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ManualAttestationSegmentRequiredReviewerRule rule = new ManualAttestationSegmentRequiredReviewerRule("manual attestation segment needs a value");
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
