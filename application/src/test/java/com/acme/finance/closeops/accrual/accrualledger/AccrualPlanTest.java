package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualPlanTest {
    @Test
    void startsInOpen() {
        AccrualPlan item = AccrualPlans.newAccrualPlan("code-415", "name-384");
        assertEquals(AccrualPlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AccrualPlan item = AccrualPlans.newAccrualPlan("code-415", "name-384");
        try {
            item.moveTo(AccrualPlanStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualPlanStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AccrualPlan item = AccrualPlans.newAccrualPlan("code-415", "name-384");
        item.setStatus(AccrualPlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualPlanStatus.OPEN), "move");
    }
}
