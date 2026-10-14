package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationForecastTest {
    @Test
    void startsInDraft() {
        ValidationForecast item = ValidationForecasts.newValidationForecast("code-201", "name-746");
        assertEquals(ValidationForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ValidationForecast item = ValidationForecasts.newValidationForecast("code-201", "name-746");
        try {
            item.moveTo(ValidationForecastStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationForecastStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ValidationForecast item = ValidationForecasts.newValidationForecast("code-201", "name-746");
        item.setStatus(ValidationForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationForecastStatus.DRAFT), "move");
    }
}
