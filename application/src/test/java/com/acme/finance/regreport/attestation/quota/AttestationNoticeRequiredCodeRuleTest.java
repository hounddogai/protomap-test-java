package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationNoticeRequiredCodeRule rule = new AttestationNoticeRequiredCodeRule("attestation notice needs an entry");
        AttestationNotice item = AttestationNotices.newAttestationNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
