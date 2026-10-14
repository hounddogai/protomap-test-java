package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictAttestationNoticeCodeLengthRule rule = new StrictAttestationNoticeCodeLengthRule(16);
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
