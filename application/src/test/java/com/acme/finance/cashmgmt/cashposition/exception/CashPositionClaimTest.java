package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionClaimTest {
    @Test
    void startsInDraft() {
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("code-586", "label-164");
        assertEquals(CashPositionClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("code-586", "label-164");
        try {
            item.moveTo(CashPositionClaimStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionClaimStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("code-586", "label-164");
        item.setStatus(CashPositionClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionClaimStatus.DRAFT), "move");
    }
}
