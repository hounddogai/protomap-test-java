package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundDraftTest {
    @Test
    void startsInPlanned() {
        FundDraft item = FundDrafts.newFundDraft("code-38", "title-162");
        assertEquals(FundDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FundDraft item = FundDrafts.newFundDraft("code-38", "title-162");
        try {
            item.moveTo(FundDraftStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundDraftStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundDraft item = FundDrafts.newFundDraft("code-38", "title-162");
        item.setStatus(FundDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundDraftStatus.PLANNED), "move");
    }
}
