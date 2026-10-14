package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationLedgerTest {
    @Test
    void startsInNew() {
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("code-517", "label-230");
        assertEquals(LenientAmortizationLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("code-517", "label-230");
        try {
            item.moveTo(LenientAmortizationLedgerStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientAmortizationLedgerStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("code-517", "label-230");
        item.setStatus(LenientAmortizationLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientAmortizationLedgerStatus.NEW), "move");
    }
}
