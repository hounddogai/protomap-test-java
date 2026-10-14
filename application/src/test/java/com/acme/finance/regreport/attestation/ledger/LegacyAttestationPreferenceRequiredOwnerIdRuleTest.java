package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LegacyAttestationPreferenceRequiredOwnerIdRule rule = new LegacyAttestationPreferenceRequiredOwnerIdRule("legacy attestation preference needs this field");
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
