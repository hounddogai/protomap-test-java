package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingWindowTest {
    @Test
    void startsInDraft() {
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("code-641", "title-533");
        assertEquals(WithholdingWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("code-641", "title-533");
        try {
            item.moveTo(WithholdingWindowStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingWindowStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("code-641", "title-533");
        item.setStatus(WithholdingWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingWindowStatus.DRAFT), "move");
    }
}
