package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationDigestRequiredTitleRule rule = new AttestationDigestRequiredTitleRule("attestation digest needs a value");
        AttestationDigest item = AttestationDigests.newAttestationDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
