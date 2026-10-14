package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMetricTest {
    @Test
    void startsInOpen() {
        ValidationMetric item = ValidationMetrics.newValidationMetric("code-330", "title-558");
        assertEquals(ValidationMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ValidationMetric item = ValidationMetrics.newValidationMetric("code-330", "title-558");
        try {
            item.moveTo(ValidationMetricStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationMetricStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ValidationMetric item = ValidationMetrics.newValidationMetric("code-330", "title-558");
        item.setStatus(ValidationMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationMetricStatus.OPEN), "move");
    }
}
