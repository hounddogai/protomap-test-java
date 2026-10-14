package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementTest {
    @Test
    void startsInIdle() {
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("code-519", "label-257");
        assertEquals(GlobalPerformanceObligationAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("code-519", "label-257");
        try {
            item.moveTo(GlobalPerformanceObligationAgreementStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPerformanceObligationAgreementStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("code-519", "label-257");
        item.setStatus(GlobalPerformanceObligationAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPerformanceObligationAgreementStatus.IDLE), "move");
    }
}
