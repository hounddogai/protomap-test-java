package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationPlanTest {
    @Test
    void startsInProposed() {
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("code-721", "title-698");
        assertEquals(ConsolidationPlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("code-721", "title-698");
        try {
            item.moveTo(ConsolidationPlanStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationPlanStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("code-721", "title-698");
        item.setStatus(ConsolidationPlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationPlanStatus.PROPOSED), "move");
    }
}
