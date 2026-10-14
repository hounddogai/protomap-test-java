package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyForecastTemplateTest {
    @Test
    void startsInProposed() {
        LegacyForecastTemplate item = LegacyForecastTemplates.newLegacyForecastTemplate("code-393", "label-335");
        assertEquals(LegacyForecastTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyForecastTemplate item = LegacyForecastTemplates.newLegacyForecastTemplate("code-393", "label-335");
        try {
            item.moveTo(LegacyForecastTemplateStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyForecastTemplateStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyForecastTemplate item = LegacyForecastTemplates.newLegacyForecastTemplate("code-393", "label-335");
        item.setStatus(LegacyForecastTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyForecastTemplateStatus.PROPOSED), "move");
    }
}
