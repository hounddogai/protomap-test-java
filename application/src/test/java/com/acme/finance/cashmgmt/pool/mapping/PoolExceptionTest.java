package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolExceptionTest {
    @Test
    void startsInCreated() {
        PoolException item = PoolExceptions.newPoolException("code-508", "name-516");
        assertEquals(PoolExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PoolException item = PoolExceptions.newPoolException("code-508", "name-516");
        try {
            item.moveTo(PoolExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PoolException item = PoolExceptions.newPoolException("code-508", "name-516");
        item.setStatus(PoolExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolExceptionStatus.CREATED), "move");
    }
}
