package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposurePlanTest {
    @Test
    void startsInPlanned() {
        ExposurePlan item = ExposurePlans.newExposurePlan("code-776", "title-226");
        assertEquals(ExposurePlanStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ExposurePlan item = ExposurePlans.newExposurePlan("code-776", "title-226");
        try {
            item.moveTo(ExposurePlanStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposurePlanStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ExposurePlan item = ExposurePlans.newExposurePlan("code-776", "title-226");
        item.setStatus(ExposurePlanStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposurePlanStatus.PLANNED), "move");
    }
}
