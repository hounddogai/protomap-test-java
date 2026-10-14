package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractExceptionTest {
    @Test
    void startsInProposed() {
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("code-840", "title-820");
        assertEquals(FallbackContractExceptionStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("code-840", "title-820");
        try {
            item.moveTo(FallbackContractExceptionStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackContractExceptionStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("code-840", "title-820");
        item.setStatus(FallbackContractExceptionStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackContractExceptionStatus.PROPOSED), "move");
    }
}
