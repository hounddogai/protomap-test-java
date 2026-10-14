package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyValidationThresholdTest {
    @Test
    void startsInOpen() {
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("code-75", "label-424");
        assertEquals(LegacyValidationThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("code-75", "label-424");
        try {
            item.moveTo(LegacyValidationThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyValidationThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("code-75", "label-424");
        item.setStatus(LegacyValidationThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyValidationThresholdStatus.OPEN), "move");
    }
}
