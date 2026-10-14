package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationDigestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AttestationDigestRevisionRangeRule rule = new AttestationDigestRevisionRangeRule(120, 1000);
        AttestationDigest item = AttestationDigests.newAttestationDigest("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
