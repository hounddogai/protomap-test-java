package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationOverrideCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        AttestationOverrideCapacityRangeRule rule = new AttestationOverrideCapacityRangeRule(120, 120);
        AttestationOverride item = AttestationOverrides.newAttestationOverride("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
