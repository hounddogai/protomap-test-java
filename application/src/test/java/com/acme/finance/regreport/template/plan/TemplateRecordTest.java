package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateRecordTest {
    @Test
    void startsInRequested() {
        TemplateRecord item = TemplateRecords.newTemplateRecord("code-108", "name-781");
        assertEquals(TemplateRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        TemplateRecord item = TemplateRecords.newTemplateRecord("code-108", "name-781");
        try {
            item.moveTo(TemplateRecordStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateRecordStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateRecord item = TemplateRecords.newTemplateRecord("code-108", "name-781");
        item.setStatus(TemplateRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateRecordStatus.REQUESTED), "move");
    }
}
