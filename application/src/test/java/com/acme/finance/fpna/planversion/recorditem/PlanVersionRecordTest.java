package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionRecordTest {
    @Test
    void startsInCreated() {
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        assertEquals(PlanVersionRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        try {
            item.moveTo(PlanVersionRecordStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionRecordStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        item.setStatus(PlanVersionRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionRecordStatus.CREATED), "move");
    }
}
