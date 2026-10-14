package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDriverDigestTest {
    @Test
    void startsInNew() {
        LenientDriverDigest item = LenientDriverDigests.newLenientDriverDigest("code-203", "title-489");
        assertEquals(LenientDriverDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LenientDriverDigest item = LenientDriverDigests.newLenientDriverDigest("code-203", "title-489");
        try {
            item.moveTo(LenientDriverDigestStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientDriverDigestStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientDriverDigest item = LenientDriverDigests.newLenientDriverDigest("code-203", "title-489");
        item.setStatus(LenientDriverDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientDriverDigestStatus.NEW), "move");
    }
}
