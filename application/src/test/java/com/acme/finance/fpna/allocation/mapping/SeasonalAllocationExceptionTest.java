package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionTest {
    @Test
    void startsInPlanned() {
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("code-875", "name-312");
        assertEquals(SeasonalAllocationExceptionStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("code-875", "name-312");
        try {
            item.moveTo(SeasonalAllocationExceptionStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAllocationExceptionStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("code-875", "name-312");
        item.setStatus(SeasonalAllocationExceptionStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAllocationExceptionStatus.PLANNED), "move");
    }
}
