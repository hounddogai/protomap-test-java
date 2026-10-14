package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractRecordTest {
    @Test
    void startsInIdle() {
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        assertEquals(FallbackContractRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        try {
            item.moveTo(FallbackContractRecordStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackContractRecordStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        item.setStatus(FallbackContractRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackContractRecordStatus.IDLE), "move");
    }
}
