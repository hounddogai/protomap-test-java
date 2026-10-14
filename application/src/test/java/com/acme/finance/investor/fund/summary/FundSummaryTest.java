package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundSummaryTest {
    @Test
    void startsInDraft() {
        FundSummary item = FundSummaries.newFundSummary("code-332", "name-84");
        assertEquals(FundSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        FundSummary item = FundSummaries.newFundSummary("code-332", "name-84");
        try {
            item.moveTo(FundSummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundSummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FundSummary item = FundSummaries.newFundSummary("code-332", "name-84");
        item.setStatus(FundSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundSummaryStatus.DRAFT), "move");
    }
}
