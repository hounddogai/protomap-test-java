package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualValidationSlotTest {
    @Test
    void startsInOpen() {
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        assertEquals(ManualValidationSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        try {
            item.moveTo(ManualValidationSlotStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualValidationSlotStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        item.setStatus(ManualValidationSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualValidationSlotStatus.OPEN), "move");
    }
}
