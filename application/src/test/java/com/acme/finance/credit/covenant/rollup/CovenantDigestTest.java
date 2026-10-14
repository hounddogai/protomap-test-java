package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantDigestTest {
    @Test
    void startsInPlanned() {
        CovenantDigest item = CovenantDigests.newCovenantDigest("code-115", "label-940");
        assertEquals(CovenantDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        CovenantDigest item = CovenantDigests.newCovenantDigest("code-115", "label-940");
        try {
            item.moveTo(CovenantDigestStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantDigestStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CovenantDigest item = CovenantDigests.newCovenantDigest("code-115", "label-940");
        item.setStatus(CovenantDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantDigestStatus.PLANNED), "move");
    }
}
