package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionTest {
    @Test
    void startsInRequested() {
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("code-604", "label-813");
        assertEquals(PrimaryFilingExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("code-604", "label-813");
        try {
            item.moveTo(PrimaryFilingExceptionStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryFilingExceptionStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("code-604", "label-813");
        item.setStatus(PrimaryFilingExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryFilingExceptionStatus.REQUESTED), "move");
    }
}
