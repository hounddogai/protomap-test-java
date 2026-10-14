package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingForecastTest {
    @Test
    void startsInNew() {
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("code-43", "title-426");
        assertEquals(WithholdingForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("code-43", "title-426");
        try {
            item.moveTo(WithholdingForecastStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingForecastStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("code-43", "title-426");
        item.setStatus(WithholdingForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingForecastStatus.NEW), "move");
    }
}
