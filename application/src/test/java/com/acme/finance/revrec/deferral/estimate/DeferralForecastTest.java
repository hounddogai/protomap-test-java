package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralForecastTest {
    @Test
    void startsInPlanned() {
        DeferralForecast item = DeferralForecasts.newDeferralForecast("code-853", "label-512");
        assertEquals(DeferralForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DeferralForecast item = DeferralForecasts.newDeferralForecast("code-853", "label-512");
        try {
            item.moveTo(DeferralForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralForecast item = DeferralForecasts.newDeferralForecast("code-853", "label-512");
        item.setStatus(DeferralForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralForecastStatus.PLANNED), "move");
    }
}
