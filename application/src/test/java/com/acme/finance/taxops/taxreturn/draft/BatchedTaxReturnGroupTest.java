package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupTest {
    @Test
    void startsInRequested() {
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("code-894", "label-244");
        assertEquals(BatchedTaxReturnGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("code-894", "label-244");
        try {
            item.moveTo(BatchedTaxReturnGroupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedTaxReturnGroupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("code-894", "label-244");
        item.setStatus(BatchedTaxReturnGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedTaxReturnGroupStatus.REQUESTED), "move");
    }
}
