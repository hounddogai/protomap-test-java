package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionItemTest {
    @Test
    void startsInCreated() {
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        assertEquals(CappedPlanVersionItemStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        try {
            item.moveTo(CappedPlanVersionItemStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPlanVersionItemStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        item.setStatus(CappedPlanVersionItemStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPlanVersionItemStatus.CREATED), "move");
    }
}
