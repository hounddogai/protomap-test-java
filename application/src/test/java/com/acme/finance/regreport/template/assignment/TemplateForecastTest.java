package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateForecastTest {
    @Test
    void startsInDraft() {
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        assertEquals(TemplateForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        try {
            item.moveTo(TemplateForecastStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateForecastStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        item.setStatus(TemplateForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateForecastStatus.DRAFT), "move");
    }
}
