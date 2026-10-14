package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTemplateRecordTest {
    @Test
    void startsInRequested() {
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("code-645", "name-668");
        assertEquals(FallbackTemplateRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("code-645", "name-668");
        try {
            item.moveTo(FallbackTemplateRecordStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTemplateRecordStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("code-645", "name-668");
        item.setStatus(FallbackTemplateRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTemplateRecordStatus.REQUESTED), "move");
    }
}
