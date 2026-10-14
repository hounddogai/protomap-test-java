package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingExceptionTest {
    @Test
    void startsInProposed() {
        FilingException item = FilingExceptions.newFilingException("code-481", "label-384");
        assertEquals(FilingExceptionStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingException item = FilingExceptions.newFilingException("code-481", "label-384");
        try {
            item.moveTo(FilingExceptionStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingExceptionStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingException item = FilingExceptions.newFilingException("code-481", "label-384");
        item.setStatus(FilingExceptionStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingExceptionStatus.PROPOSED), "move");
    }
}
