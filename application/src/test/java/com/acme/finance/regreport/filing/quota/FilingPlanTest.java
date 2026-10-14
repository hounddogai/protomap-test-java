package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPlanTest {
    @Test
    void startsInDraft() {
        FilingPlan item = FilingPlans.newFilingPlan("code-135", "label-969");
        assertEquals(FilingPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FilingPlan item = FilingPlans.newFilingPlan("code-135", "label-969");
        try {
            item.moveTo(FilingPlanStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingPlanStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FilingPlan item = FilingPlans.newFilingPlan("code-135", "label-969");
        item.setStatus(FilingPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingPlanStatus.DRAFT), "move");
    }
}
