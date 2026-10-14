package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationNoticeNameLengthRule rule = new AttestationNoticeNameLengthRule(86400);
        AttestationNotice item = AttestationNotices.newAttestationNotice("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
