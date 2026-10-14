package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationNoticeCodeLengthRule rule = new AttestationNoticeCodeLengthRule(3600);
        AttestationNotice item = AttestationNotices.newAttestationNotice("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
