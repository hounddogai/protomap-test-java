package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioForecastTest {
    @Test
    void startsInNew() {
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("code-750", "label-547");
        assertEquals(ScenarioForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("code-750", "label-547");
        try {
            item.moveTo(ScenarioForecastStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioForecastStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("code-750", "label-547");
        item.setStatus(ScenarioForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioForecastStatus.NEW), "move");
    }
}
