package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTierTest {
    @Test
    void startsInDraft() {
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("code-307", "name-732");
        assertEquals(LimitBreachTierStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("code-307", "name-732");
        try {
            item.moveTo(LimitBreachTierStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachTierStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("code-307", "name-732");
        item.setStatus(LimitBreachTierStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachTierStatus.DRAFT), "move");
    }
}
