package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralForecastTest {
    @Test
    void startsInNew() {
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("code-202", "label-597");
        assertEquals(ManualDeferralForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("code-202", "label-597");
        try {
            item.moveTo(ManualDeferralForecastStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualDeferralForecastStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("code-202", "label-597");
        item.setStatus(ManualDeferralForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualDeferralForecastStatus.NEW), "move");
    }
}
