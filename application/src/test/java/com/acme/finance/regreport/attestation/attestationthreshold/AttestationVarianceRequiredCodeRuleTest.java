package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationVarianceRequiredCodeRule rule = new AttestationVarianceRequiredCodeRule("attestation variance needs an entry");
        AttestationVariance item = AttestationVariances.newAttestationVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
