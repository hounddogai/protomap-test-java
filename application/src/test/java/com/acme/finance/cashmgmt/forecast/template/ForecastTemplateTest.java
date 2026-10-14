package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastTemplateTest {
    @Test
    void startsInCreated() {
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("code-123", "name-477");
        assertEquals(ForecastTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("code-123", "name-477");
        try {
            item.moveTo(ForecastTemplateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastTemplateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("code-123", "name-477");
        item.setStatus(ForecastTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastTemplateStatus.CREATED), "move");
    }
}
