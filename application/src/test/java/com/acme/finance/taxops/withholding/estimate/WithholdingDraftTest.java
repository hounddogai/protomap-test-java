package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingDraftTest {
    @Test
    void startsInProposed() {
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        assertEquals(WithholdingDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        try {
            item.moveTo(WithholdingDraftStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingDraftStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        item.setStatus(WithholdingDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingDraftStatus.PROPOSED), "move");
    }
}
