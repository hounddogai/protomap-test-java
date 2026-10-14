package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryTest {
    @Test
    void startsInIdle() {
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        assertEquals(LenientAmortizationSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        try {
            item.moveTo(LenientAmortizationSummaryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientAmortizationSummaryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("code-215", "title-740");
        item.setStatus(LenientAmortizationSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientAmortizationSummaryStatus.IDLE), "move");
    }
}
