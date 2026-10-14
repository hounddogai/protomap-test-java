package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachForecastTest {
    @Test
    void startsInIdle() {
        SeasonalPolicyBreachForecast item = SeasonalPolicyBreachForecasts.newSeasonalPolicyBreachForecast("code-932", "name-133");
        assertEquals(SeasonalPolicyBreachForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalPolicyBreachForecast item = SeasonalPolicyBreachForecasts.newSeasonalPolicyBreachForecast("code-932", "name-133");
        try {
            item.moveTo(SeasonalPolicyBreachForecastStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPolicyBreachForecastStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalPolicyBreachForecast item = SeasonalPolicyBreachForecasts.newSeasonalPolicyBreachForecast("code-932", "name-133");
        item.setStatus(SeasonalPolicyBreachForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPolicyBreachForecastStatus.IDLE), "move");
    }
}
