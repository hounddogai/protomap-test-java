package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionTest {
    @Test
    void startsInDraft() {
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("code-946", "label-920");
        assertEquals(RegionalProvisionExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("code-946", "label-920");
        try {
            item.moveTo(RegionalProvisionExceptionStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalProvisionExceptionStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("code-946", "label-920");
        item.setStatus(RegionalProvisionExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalProvisionExceptionStatus.DRAFT), "move");
    }
}
