package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachEntryTest {
    @Test
    void startsInOpen() {
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("code-417", "title-543");
        assertEquals(PolicyBreachEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("code-417", "title-543");
        try {
            item.moveTo(PolicyBreachEntryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachEntryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("code-417", "title-543");
        item.setStatus(PolicyBreachEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachEntryStatus.OPEN), "move");
    }
}
