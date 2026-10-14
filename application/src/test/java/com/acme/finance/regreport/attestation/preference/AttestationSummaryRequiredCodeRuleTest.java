package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationSummaryRequiredCodeRule rule = new AttestationSummaryRequiredCodeRule("attestation summary needs a value");
        AttestationSummary item = AttestationSummaries.newAttestationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
