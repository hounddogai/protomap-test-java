package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryContractRequestTest {
    @Test
    void startsInIdle() {
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("code-843", "name-242");
        assertEquals(PrimaryContractRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("code-843", "name-242");
        try {
            item.moveTo(PrimaryContractRequestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryContractRequestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("code-843", "name-242");
        item.setStatus(PrimaryContractRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryContractRequestStatus.IDLE), "move");
    }
}
