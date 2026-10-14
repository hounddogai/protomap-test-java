package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineSummaryTest {
    @Test
    void startsInProposed() {
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("code-807", "name-984");
        assertEquals(CreditLineSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("code-807", "name-984");
        try {
            item.moveTo(CreditLineSummaryStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineSummaryStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("code-807", "name-984");
        item.setStatus(CreditLineSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineSummaryStatus.PROPOSED), "move");
    }
}
