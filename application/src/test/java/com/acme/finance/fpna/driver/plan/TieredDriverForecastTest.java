package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverForecastTest {
    @Test
    void startsInDraft() {
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("code-923", "name-419");
        assertEquals(TieredDriverForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("code-923", "name-419");
        try {
            item.moveTo(TieredDriverForecastStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDriverForecastStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("code-923", "name-419");
        item.setStatus(TieredDriverForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDriverForecastStatus.DRAFT), "move");
    }
}
