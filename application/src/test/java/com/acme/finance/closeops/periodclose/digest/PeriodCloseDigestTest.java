package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseDigestTest {
    @Test
    void startsInDraft() {
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("code-477", "label-91");
        assertEquals(PeriodCloseDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("code-477", "label-91");
        try {
            item.moveTo(PeriodCloseDigestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseDigestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("code-477", "label-91");
        item.setStatus(PeriodCloseDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseDigestStatus.DRAFT), "move");
    }
}
