package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryTest {
    @Test
    void startsInCreated() {
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("code-959", "title-55");
        assertEquals(CappedAmortizationSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("code-959", "title-55");
        try {
            item.moveTo(CappedAmortizationSummaryStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAmortizationSummaryStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("code-959", "title-55");
        item.setStatus(CappedAmortizationSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAmortizationSummaryStatus.CREATED), "move");
    }
}
