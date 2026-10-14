package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationProfileCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AttestationProfileCeilingRangeRule rule = new AttestationProfileCeilingRangeRule(7.0, 1161.8);
        AttestationProfile item = AttestationProfiles.newAttestationProfile("x", "y");
        item.setCeiling(1163.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
