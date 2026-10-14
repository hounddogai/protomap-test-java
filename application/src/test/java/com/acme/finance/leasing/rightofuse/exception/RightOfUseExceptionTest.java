package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionTest {
    @Test
    void startsInCreated() {
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("code-307", "name-632");
        assertEquals(RightOfUseExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("code-307", "name-632");
        try {
            item.moveTo(RightOfUseExceptionStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseExceptionStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("code-307", "name-632");
        item.setStatus(RightOfUseExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseExceptionStatus.CREATED), "move");
    }
}
