package com.acme.finance.revrec.deferral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDeferralForecastTest {
    @Test
    void startsInIdle() {
        RollingDeferralForecast item = RollingDeferralForecasts.newRollingDeferralForecast("code-298", "title-272");
        assertEquals(RollingDeferralForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RollingDeferralForecast item = RollingDeferralForecasts.newRollingDeferralForecast("code-298", "title-272");
        try {
            item.moveTo(RollingDeferralForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingDeferralForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingDeferralForecast item = RollingDeferralForecasts.newRollingDeferralForecast("code-298", "title-272");
        item.setStatus(RollingDeferralForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingDeferralForecastStatus.IDLE), "move");
    }
}
