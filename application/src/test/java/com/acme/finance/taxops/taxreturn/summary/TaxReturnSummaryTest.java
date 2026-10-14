package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSummaryTest {
    @Test
    void startsInRequested() {
        TaxReturnSummary item = TaxReturnSummaries.newTaxReturnSummary("code-991", "label-220");
        assertEquals(TaxReturnSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxReturnSummary item = TaxReturnSummaries.newTaxReturnSummary("code-991", "label-220");
        try {
            item.moveTo(TaxReturnSummaryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnSummaryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxReturnSummary item = TaxReturnSummaries.newTaxReturnSummary("code-991", "label-220");
        item.setStatus(TaxReturnSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnSummaryStatus.REQUESTED), "move");
    }
}
