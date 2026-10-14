package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationRequestTitleLengthRule rule = new AttestationRequestTitleLengthRule(120);
        AttestationRequest item = AttestationRequests.newAttestationRequest("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
