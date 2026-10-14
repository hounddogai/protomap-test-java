package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationSummaryRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AttestationSummaryRevisionRangeRule rule = new AttestationSummaryRevisionRangeRule(16, 3600);
        AttestationSummary item = AttestationSummaries.newAttestationSummary("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
