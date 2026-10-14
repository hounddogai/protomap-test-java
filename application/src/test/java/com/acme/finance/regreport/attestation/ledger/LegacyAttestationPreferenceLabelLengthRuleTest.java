package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyAttestationPreferenceLabelLengthRule rule = new LegacyAttestationPreferenceLabelLengthRule(86400);
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
