package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastTest {
    @Test
    void startsInDraft() {
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        assertEquals(DefaultPolicyBreachForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        try {
            item.moveTo(DefaultPolicyBreachForecastStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPolicyBreachForecastStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        item.setStatus(DefaultPolicyBreachForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPolicyBreachForecastStatus.DRAFT), "move");
    }
}
