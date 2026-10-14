package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualAttestationSegmentTitleLengthRule rule = new ManualAttestationSegmentTitleLengthRule(255);
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
