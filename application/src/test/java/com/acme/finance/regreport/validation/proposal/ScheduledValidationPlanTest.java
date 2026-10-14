package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationPlanTest {
    @Test
    void startsInProposed() {
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("code-500", "name-389");
        assertEquals(ScheduledValidationPlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("code-500", "name-389");
        try {
            item.moveTo(ScheduledValidationPlanStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledValidationPlanStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("code-500", "name-389");
        item.setStatus(ScheduledValidationPlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledValidationPlanStatus.PROPOSED), "move");
    }
}
