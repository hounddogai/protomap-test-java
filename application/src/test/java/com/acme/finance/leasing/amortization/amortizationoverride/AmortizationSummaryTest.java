package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationSummaryTest {
    @Test
    void startsInDraft() {
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("code-720", "label-872");
        assertEquals(AmortizationSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("code-720", "label-872");
        try {
            item.moveTo(AmortizationSummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationSummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("code-720", "label-872");
        item.setStatus(AmortizationSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationSummaryStatus.DRAFT), "move");
    }
}
