package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDeferralForecastTest {
    @Test
    void startsInProposed() {
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        assertEquals(TieredDeferralForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        try {
            item.moveTo(TieredDeferralForecastStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDeferralForecastStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        item.setStatus(TieredDeferralForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDeferralForecastStatus.PROPOSED), "move");
    }
}
