package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionTest {
    @Test
    void startsInCreated() {
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        assertEquals(PrimaryAllocationExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        try {
            item.moveTo(PrimaryAllocationExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAllocationExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        item.setStatus(PrimaryAllocationExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAllocationExceptionStatus.CREATED), "move");
    }
}
