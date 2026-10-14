package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAllocationExceptionTest {
    @Test
    void startsInCreated() {
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        assertEquals(ScheduledAllocationExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        try {
            item.moveTo(ScheduledAllocationExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledAllocationExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        item.setStatus(ScheduledAllocationExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledAllocationExceptionStatus.CREATED), "move");
    }
}
