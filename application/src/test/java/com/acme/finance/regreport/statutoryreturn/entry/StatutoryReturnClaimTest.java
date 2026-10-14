package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnClaimTest {
    @Test
    void startsInNew() {
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        assertEquals(StatutoryReturnClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        try {
            item.moveTo(StatutoryReturnClaimStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnClaimStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        item.setStatus(StatutoryReturnClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnClaimStatus.NEW), "move");
    }
}
