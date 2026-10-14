package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantPlanTest {
    @Test
    void startsInOpen() {
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        assertEquals(CovenantPlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        try {
            item.moveTo(CovenantPlanStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantPlanStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        item.setStatus(CovenantPlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantPlanStatus.OPEN), "move");
    }
}
