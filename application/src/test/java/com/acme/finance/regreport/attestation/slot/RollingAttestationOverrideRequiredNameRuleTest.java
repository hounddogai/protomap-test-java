package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAttestationOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingAttestationOverrideRequiredNameRule rule = new RollingAttestationOverrideRequiredNameRule("rolling attestation override needs this field");
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
