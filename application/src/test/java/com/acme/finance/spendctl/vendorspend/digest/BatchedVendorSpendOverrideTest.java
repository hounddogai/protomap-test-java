package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideTest {
    @Test
    void startsInPlanned() {
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("code-405", "name-254");
        assertEquals(BatchedVendorSpendOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("code-405", "name-254");
        try {
            item.moveTo(BatchedVendorSpendOverrideStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedVendorSpendOverrideStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("code-405", "name-254");
        item.setStatus(BatchedVendorSpendOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedVendorSpendOverrideStatus.PLANNED), "move");
    }
}
