package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureQuotaTest {
    @Test
    void startsInNew() {
        ExposureQuota item = ExposureQuotas.newExposureQuota("code-424", "label-237");
        assertEquals(ExposureQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ExposureQuota item = ExposureQuotas.newExposureQuota("code-424", "label-237");
        try {
            item.moveTo(ExposureQuotaStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureQuotaStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ExposureQuota item = ExposureQuotas.newExposureQuota("code-424", "label-237");
        item.setStatus(ExposureQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureQuotaStatus.NEW), "move");
    }
}
