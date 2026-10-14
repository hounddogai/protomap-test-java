package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseTierTest {
    @Test
    void startsInProposed() {
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        assertEquals(PeriodCloseTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        try {
            item.moveTo(PeriodCloseTierStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseTierStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        item.setStatus(PeriodCloseTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseTierStatus.PROPOSED), "move");
    }
}
