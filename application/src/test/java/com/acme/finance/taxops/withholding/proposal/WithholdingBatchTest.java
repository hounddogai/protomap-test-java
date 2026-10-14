package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingBatchTest {
    @Test
    void startsInPlanned() {
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("code-492", "label-321");
        assertEquals(WithholdingBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("code-492", "label-321");
        try {
            item.moveTo(WithholdingBatchStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingBatchStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("code-492", "label-321");
        item.setStatus(WithholdingBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingBatchStatus.PLANNED), "move");
    }
}
