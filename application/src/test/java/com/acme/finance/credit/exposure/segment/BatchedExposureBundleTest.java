package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedExposureBundleTest {
    @Test
    void startsInCreated() {
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        assertEquals(BatchedExposureBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        try {
            item.moveTo(BatchedExposureBundleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedExposureBundleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        item.setStatus(BatchedExposureBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedExposureBundleStatus.CREATED), "move");
    }
}
