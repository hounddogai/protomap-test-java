package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationDigestTitleLengthRule rule = new AttestationDigestTitleLengthRule(3600);
        AttestationDigest item = AttestationDigests.newAttestationDigest("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
