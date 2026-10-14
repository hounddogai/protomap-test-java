package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationBaselineNameLengthRule rule = new AttestationBaselineNameLengthRule(32);
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
