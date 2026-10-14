package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationAgreementTest {
    @Test
    void startsInPlanned() {
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("code-430", "label-677");
        assertEquals(LenientPerformanceObligationAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("code-430", "label-677");
        try {
            item.moveTo(LenientPerformanceObligationAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPerformanceObligationAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("code-430", "label-677");
        item.setStatus(LenientPerformanceObligationAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPerformanceObligationAgreementStatus.PLANNED), "move");
    }
}
