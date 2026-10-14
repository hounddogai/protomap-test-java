package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPoolRuleTest {
    @Test
    void startsInNew() {
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("code-427", "name-396");
        assertEquals(PendingPoolRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("code-427", "name-396");
        try {
            item.moveTo(PendingPoolRuleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPoolRuleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("code-427", "name-396");
        item.setStatus(PendingPoolRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPoolRuleStatus.NEW), "move");
    }
}
