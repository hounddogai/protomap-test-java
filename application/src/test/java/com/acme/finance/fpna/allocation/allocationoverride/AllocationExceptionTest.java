package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationExceptionTest {
    @Test
    void startsInOpen() {
        AllocationException item = AllocationExceptions.newAllocationException("code-947", "name-217");
        assertEquals(AllocationExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AllocationException item = AllocationExceptions.newAllocationException("code-947", "name-217");
        try {
            item.moveTo(AllocationExceptionStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationExceptionStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationException item = AllocationExceptions.newAllocationException("code-947", "name-217");
        item.setStatus(AllocationExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationExceptionStatus.OPEN), "move");
    }
}
