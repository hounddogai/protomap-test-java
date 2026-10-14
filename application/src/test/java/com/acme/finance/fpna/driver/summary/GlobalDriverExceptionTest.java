package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionTest {
    @Test
    void startsInCreated() {
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        assertEquals(GlobalDriverExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        try {
            item.moveTo(GlobalDriverExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDriverExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        item.setStatus(GlobalDriverExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDriverExceptionStatus.CREATED), "move");
    }
}
