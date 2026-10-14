package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTargetTest {
    @Test
    void startsInOpen() {
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("code-933", "name-438");
        assertEquals(LimitBreachTargetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("code-933", "name-438");
        try {
            item.moveTo(LimitBreachTargetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachTargetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("code-933", "name-438");
        item.setStatus(LimitBreachTargetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachTargetStatus.OPEN), "move");
    }
}
