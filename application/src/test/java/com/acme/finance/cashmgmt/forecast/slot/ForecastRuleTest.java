package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRuleTest {
    @Test
    void startsInIdle() {
        ForecastRule item = ForecastRules.newForecastRule("code-166", "title-842");
        assertEquals(ForecastRuleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ForecastRule item = ForecastRules.newForecastRule("code-166", "title-842");
        try {
            item.moveTo(ForecastRuleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastRuleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ForecastRule item = ForecastRules.newForecastRule("code-166", "title-842");
        item.setStatus(ForecastRuleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastRuleStatus.IDLE), "move");
    }
}
