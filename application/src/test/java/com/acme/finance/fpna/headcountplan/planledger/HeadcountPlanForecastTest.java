package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanForecastTest {
    @Test
    void startsInPlanned() {
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        assertEquals(HeadcountPlanForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        try {
            item.moveTo(HeadcountPlanForecastStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanForecastStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        item.setStatus(HeadcountPlanForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanForecastStatus.PLANNED), "move");
    }
}
