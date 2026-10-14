package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementTest {
    @Test
    void startsInRequested() {
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("code-253", "label-564");
        assertEquals(PerformanceObligationAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("code-253", "label-564");
        try {
            item.moveTo(PerformanceObligationAgreementStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationAgreementStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("code-253", "label-564");
        item.setStatus(PerformanceObligationAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationAgreementStatus.REQUESTED), "move");
    }
}
