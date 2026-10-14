package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationPlanTest {
    @Test
    void startsInRequested() {
        EliminationPlan item = EliminationPlans.newEliminationPlan("code-985", "name-612");
        assertEquals(EliminationPlanStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        EliminationPlan item = EliminationPlans.newEliminationPlan("code-985", "name-612");
        try {
            item.moveTo(EliminationPlanStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationPlanStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        EliminationPlan item = EliminationPlans.newEliminationPlan("code-985", "name-612");
        item.setStatus(EliminationPlanStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationPlanStatus.REQUESTED), "move");
    }
}
