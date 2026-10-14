package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationBaselineRequiredNameRule rule = new AttestationBaselineRequiredNameRule("attestation baseline needs an entry");
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
