package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationNoticeOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        AttestationNoticeOwnerIdLengthRule rule = new AttestationNoticeOwnerIdLengthRule(120);
        AttestationNotice item = AttestationNotices.newAttestationNotice("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
