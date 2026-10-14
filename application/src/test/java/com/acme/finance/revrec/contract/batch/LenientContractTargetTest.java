package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractTargetTest {
    @Test
    void startsInNew() {
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("code-301", "name-720");
        assertEquals(LenientContractTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("code-301", "name-720");
        try {
            item.moveTo(LenientContractTargetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientContractTargetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("code-301", "name-720");
        item.setStatus(LenientContractTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientContractTargetStatus.NEW), "move");
    }
}
