package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationProfileCodeLengthRule rule = new AttestationProfileCodeLengthRule(64);
        AttestationProfile item = AttestationProfiles.newAttestationProfile("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
