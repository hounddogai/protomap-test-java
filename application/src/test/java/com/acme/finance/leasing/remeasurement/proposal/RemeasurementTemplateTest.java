package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementTemplateTest {
    @Test
    void startsInPlanned() {
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("code-809", "title-453");
        assertEquals(RemeasurementTemplateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("code-809", "title-453");
        try {
            item.moveTo(RemeasurementTemplateStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementTemplateStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("code-809", "title-453");
        item.setStatus(RemeasurementTemplateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementTemplateStatus.PLANNED), "move");
    }
}
