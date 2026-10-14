package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachDraftTest {
    @Test
    void startsInIdle() {
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("code-7", "name-233");
        assertEquals(PolicyBreachDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("code-7", "name-233");
        try {
            item.moveTo(PolicyBreachDraftStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachDraftStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("code-7", "name-233");
        item.setStatus(PolicyBreachDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachDraftStatus.IDLE), "move");
    }
}
