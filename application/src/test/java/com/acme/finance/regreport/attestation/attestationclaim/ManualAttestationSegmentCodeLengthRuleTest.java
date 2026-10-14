package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAttestationSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualAttestationSegmentCodeLengthRule rule = new ManualAttestationSegmentCodeLengthRule(32);
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
