package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationDraftTest {
    @Test
    void startsInIdle() {
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("code-159", "title-544");
        assertEquals(AmortizationDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("code-159", "title-544");
        try {
            item.moveTo(AmortizationDraftStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationDraftStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("code-159", "title-544");
        item.setStatus(AmortizationDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationDraftStatus.IDLE), "move");
    }
}
