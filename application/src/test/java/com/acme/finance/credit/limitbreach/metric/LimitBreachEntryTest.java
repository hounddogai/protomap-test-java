package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachEntryTest {
    @Test
    void startsInProposed() {
        LimitBreachEntry item = LimitBreachEntries.newLimitBreachEntry("code-123", "name-879");
        assertEquals(LimitBreachEntryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LimitBreachEntry item = LimitBreachEntries.newLimitBreachEntry("code-123", "name-879");
        try {
            item.moveTo(LimitBreachEntryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachEntryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LimitBreachEntry item = LimitBreachEntries.newLimitBreachEntry("code-123", "name-879");
        item.setStatus(LimitBreachEntryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachEntryStatus.PROPOSED), "move");
    }
}
