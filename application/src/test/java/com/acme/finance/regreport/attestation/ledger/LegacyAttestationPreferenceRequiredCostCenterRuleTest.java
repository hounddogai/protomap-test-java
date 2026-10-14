package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LegacyAttestationPreferenceRequiredCostCenterRule rule = new LegacyAttestationPreferenceRequiredCostCenterRule("legacy attestation preference needs an entry");
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
