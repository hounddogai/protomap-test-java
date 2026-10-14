package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationSummaryNameLengthRule rule = new AttestationSummaryNameLengthRule(1000);
        AttestationSummary item = AttestationSummaries.newAttestationSummary("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
