package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionDigestTest {
    @Test
    void startsInDraft() {
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("code-816", "title-841");
        assertEquals(CashPositionDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("code-816", "title-841");
        try {
            item.moveTo(CashPositionDigestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionDigestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("code-816", "title-841");
        item.setStatus(CashPositionDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionDigestStatus.DRAFT), "move");
    }
}
