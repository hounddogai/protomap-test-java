package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDriverClaimTest {
    @Test
    void startsInNew() {
        LenientDriverClaim item = LenientDriverClaims.newLenientDriverClaim("code-298", "title-893");
        assertEquals(LenientDriverClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientDriverClaim item = LenientDriverClaims.newLenientDriverClaim("code-298", "title-893");
        try {
            item.moveTo(LenientDriverClaimStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientDriverClaimStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientDriverClaim item = LenientDriverClaims.newLenientDriverClaim("code-298", "title-893");
        item.setStatus(LenientDriverClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientDriverClaimStatus.NEW), "move");
    }
}
