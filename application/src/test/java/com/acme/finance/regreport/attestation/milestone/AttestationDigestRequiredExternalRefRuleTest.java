package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationDigestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        AttestationDigestRequiredExternalRefRule rule = new AttestationDigestRequiredExternalRefRule("attestation digest needs an entry");
        AttestationDigest item = AttestationDigests.newAttestationDigest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
