package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachForecastTest {
    @Test
    void startsInRequested() {
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("code-59", "label-779");
        assertEquals(LimitBreachForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("code-59", "label-779");
        try {
            item.moveTo(LimitBreachForecastStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachForecastStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("code-59", "label-779");
        item.setStatus(LimitBreachForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachForecastStatus.REQUESTED), "move");
    }
}
