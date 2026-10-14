package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundRequestTest {
    @Test
    void startsInDraft() {
        FundRequest item = FundRequests.newFundRequest("code-26", "title-143");
        assertEquals(FundRequestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FundRequest item = FundRequests.newFundRequest("code-26", "title-143");
        try {
            item.moveTo(FundRequestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundRequestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FundRequest item = FundRequests.newFundRequest("code-26", "title-143");
        item.setStatus(FundRequestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundRequestStatus.DRAFT), "move");
    }
}
