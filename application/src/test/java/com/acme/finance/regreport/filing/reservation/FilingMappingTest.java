package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMappingTest {
    @Test
    void startsInNew() {
        FilingMapping item = FilingMappings.newFilingMapping("code-946", "label-409");
        assertEquals(FilingMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FilingMapping item = FilingMappings.newFilingMapping("code-946", "label-409");
        try {
            item.moveTo(FilingMappingStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingMappingStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingMapping item = FilingMappings.newFilingMapping("code-946", "label-409");
        item.setStatus(FilingMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingMappingStatus.NEW), "move");
    }
}
