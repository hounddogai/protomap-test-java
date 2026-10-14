package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictAttestationNoticeNameLengthRule rule = new StrictAttestationNoticeNameLengthRule(80);
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
