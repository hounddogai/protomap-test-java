package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationSummaryMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        AttestationSummaryMaximumRangeRule rule = new AttestationSummaryMaximumRangeRule(1.8, 2080.9);
        AttestationSummary item = AttestationSummaries.newAttestationSummary("x", "y");
        item.setMaximum(2082.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
