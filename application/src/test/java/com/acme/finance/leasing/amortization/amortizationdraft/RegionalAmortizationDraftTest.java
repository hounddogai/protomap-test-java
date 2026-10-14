package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAmortizationDraftTest {
    @Test
    void startsInPlanned() {
        RegionalAmortizationDraft item = RegionalAmortizationDrafts.newRegionalAmortizationDraft("code-805", "title-81");
        assertEquals(RegionalAmortizationDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalAmortizationDraft item = RegionalAmortizationDrafts.newRegionalAmortizationDraft("code-805", "title-81");
        try {
            item.moveTo(RegionalAmortizationDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAmortizationDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalAmortizationDraft item = RegionalAmortizationDrafts.newRegionalAmortizationDraft("code-805", "title-81");
        item.setStatus(RegionalAmortizationDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAmortizationDraftStatus.PLANNED), "move");
    }
}
