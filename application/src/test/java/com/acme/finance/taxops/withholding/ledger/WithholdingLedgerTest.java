package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingLedgerTest {
    @Test
    void startsInDraft() {
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("code-774", "name-937");
        assertEquals(WithholdingLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("code-774", "name-937");
        try {
            item.moveTo(WithholdingLedgerStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingLedgerStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("code-774", "name-937");
        item.setStatus(WithholdingLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingLedgerStatus.DRAFT), "move");
    }
}
