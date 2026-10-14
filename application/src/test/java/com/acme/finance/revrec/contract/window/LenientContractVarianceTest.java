package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractVarianceTest {
    @Test
    void startsInDraft() {
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        assertEquals(LenientContractVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        try {
            item.moveTo(LenientContractVarianceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientContractVarianceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        item.setStatus(LenientContractVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientContractVarianceStatus.DRAFT), "move");
    }
}
