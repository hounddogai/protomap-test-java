package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackProvisionRecordTest {
    @Test
    void startsInNew() {
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        assertEquals(FallbackProvisionRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        try {
            item.moveTo(FallbackProvisionRecordStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackProvisionRecordStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        item.setStatus(FallbackProvisionRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackProvisionRecordStatus.NEW), "move");
    }
}
