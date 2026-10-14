package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftTest {
    @Test
    void startsInCreated() {
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("code-157", "label-127");
        assertEquals(GlobalCashPositionDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("code-157", "label-127");
        try {
            item.moveTo(GlobalCashPositionDraftStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCashPositionDraftStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("code-157", "label-127");
        item.setStatus(GlobalCashPositionDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCashPositionDraftStatus.CREATED), "move");
    }
}
