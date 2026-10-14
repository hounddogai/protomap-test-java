package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAttestationOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingAttestationOverrideNameLengthRule rule = new RollingAttestationOverrideNameLengthRule(80);
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
