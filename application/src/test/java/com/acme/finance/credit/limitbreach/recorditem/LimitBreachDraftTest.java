package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachDraftTest {
    @Test
    void startsInProposed() {
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("code-574", "title-584");
        assertEquals(LimitBreachDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("code-574", "title-584");
        try {
            item.moveTo(LimitBreachDraftStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachDraftStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("code-574", "title-584");
        item.setStatus(LimitBreachDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachDraftStatus.PROPOSED), "move");
    }
}
