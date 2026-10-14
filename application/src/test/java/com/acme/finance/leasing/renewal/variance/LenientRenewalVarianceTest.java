package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRenewalVarianceTest {
    @Test
    void startsInNew() {
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("code-226", "title-594");
        assertEquals(LenientRenewalVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("code-226", "title-594");
        try {
            item.moveTo(LenientRenewalVarianceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRenewalVarianceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("code-226", "title-594");
        item.setStatus(LenientRenewalVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRenewalVarianceStatus.NEW), "move");
    }
}
