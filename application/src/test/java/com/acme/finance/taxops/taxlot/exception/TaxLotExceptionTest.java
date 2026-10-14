package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotExceptionTest {
    @Test
    void startsInDraft() {
        TaxLotException item = TaxLotExceptions.newTaxLotException("code-287", "name-689");
        assertEquals(TaxLotExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        TaxLotException item = TaxLotExceptions.newTaxLotException("code-287", "name-689");
        try {
            item.moveTo(TaxLotExceptionStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotExceptionStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TaxLotException item = TaxLotExceptions.newTaxLotException("code-287", "name-689");
        item.setStatus(TaxLotExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotExceptionStatus.DRAFT), "move");
    }
}
