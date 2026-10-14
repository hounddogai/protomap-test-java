package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreTest {
    @Test
    void startsInDraft() {
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("code-194", "title-331");
        assertEquals(DefaultAttestationScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("code-194", "title-331");
        try {
            item.moveTo(DefaultAttestationScoreStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultAttestationScoreStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("code-194", "title-331");
        item.setStatus(DefaultAttestationScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultAttestationScoreStatus.DRAFT), "move");
    }
}
