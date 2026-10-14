package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationNoticeRequiredNameRule rule = new AttestationNoticeRequiredNameRule("attestation notice needs this field");
        AttestationNotice item = AttestationNotices.newAttestationNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
