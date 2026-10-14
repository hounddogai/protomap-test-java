package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationProfileRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationProfileRequiredTitleRule rule = new AttestationProfileRequiredTitleRule("attestation profile needs a value");
        AttestationProfile item = AttestationProfiles.newAttestationProfile("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
