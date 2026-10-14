package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedProvisionExceptionTest {
    @Test
    void startsInOpen() {
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("code-695", "title-329");
        assertEquals(CappedProvisionExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("code-695", "title-329");
        try {
            item.moveTo(CappedProvisionExceptionStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedProvisionExceptionStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("code-695", "title-329");
        item.setStatus(CappedProvisionExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedProvisionExceptionStatus.OPEN), "move");
    }
}
