package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationBundleRequiredCodeRule rule = new AttestationBundleRequiredCodeRule("attestation bundle needs an entry");
        AttestationBundle item = AttestationBundles.newAttestationBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
