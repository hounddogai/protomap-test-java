package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestTest {
    @Test
    void startsInCreated() {
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        assertEquals(BatchedPaymentScheduleManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        try {
            item.moveTo(BatchedPaymentScheduleManifestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPaymentScheduleManifestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        item.setStatus(BatchedPaymentScheduleManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPaymentScheduleManifestStatus.CREATED), "move");
    }
}
