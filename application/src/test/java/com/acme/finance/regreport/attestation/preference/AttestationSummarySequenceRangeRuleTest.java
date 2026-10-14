package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationSummarySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AttestationSummarySequenceRangeRule rule = new AttestationSummarySequenceRangeRule(80, 120);
        AttestationSummary item = AttestationSummaries.newAttestationSummary("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
