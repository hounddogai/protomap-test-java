package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        StrictAttestationNoticeNotesLengthRule rule = new StrictAttestationNoticeNotesLengthRule(255);
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
