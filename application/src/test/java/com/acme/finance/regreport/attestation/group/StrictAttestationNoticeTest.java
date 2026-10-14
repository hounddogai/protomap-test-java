package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeTest {
    @Test
    void startsInCreated() {
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("code-849", "name-544");
        assertEquals(StrictAttestationNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("code-849", "name-544");
        try {
            item.moveTo(StrictAttestationNoticeStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAttestationNoticeStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("code-849", "name-544");
        item.setStatus(StrictAttestationNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAttestationNoticeStatus.CREATED), "move");
    }
}
