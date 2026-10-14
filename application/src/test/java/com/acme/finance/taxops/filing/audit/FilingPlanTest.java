package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPlanTest {
    @Test
    void startsInOpen() {
        FilingPlan item = FilingPlans.newFilingPlan("code-640", "label-230");
        assertEquals(FilingPlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FilingPlan item = FilingPlans.newFilingPlan("code-640", "label-230");
        try {
            item.moveTo(FilingPlanStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingPlanStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingPlan item = FilingPlans.newFilingPlan("code-640", "label-230");
        item.setStatus(FilingPlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingPlanStatus.OPEN), "move");
    }
}
