package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerTest {
    @Test
    void startsInCreated() {
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        assertEquals(LenientPerformanceObligationLedgerStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        try {
            item.moveTo(LenientPerformanceObligationLedgerStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPerformanceObligationLedgerStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        item.setStatus(LenientPerformanceObligationLedgerStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPerformanceObligationLedgerStatus.CREATED), "move");
    }
}
