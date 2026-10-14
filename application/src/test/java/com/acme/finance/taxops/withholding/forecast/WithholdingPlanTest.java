package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingPlanTest {
    @Test
    void startsInCreated() {
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("code-427", "name-463");
        assertEquals(WithholdingPlanStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("code-427", "name-463");
        try {
            item.moveTo(WithholdingPlanStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingPlanStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("code-427", "name-463");
        item.setStatus(WithholdingPlanStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingPlanStatus.CREATED), "move");
    }
}
