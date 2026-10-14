package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleTest {
    @Test
    void startsInCreated() {
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        assertEquals(AdaptiveForecastRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        try {
            item.moveTo(AdaptiveForecastRuleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveForecastRuleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        item.setStatus(AdaptiveForecastRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveForecastRuleStatus.CREATED), "move");
    }
}
