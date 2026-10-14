package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionRequestTest {
    @Test
    void startsInPlanned() {
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("code-279", "label-808");
        assertEquals(ProvisionRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("code-279", "label-808");
        try {
            item.moveTo(ProvisionRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("code-279", "label-808");
        item.setStatus(ProvisionRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionRequestStatus.PLANNED), "move");
    }
}
