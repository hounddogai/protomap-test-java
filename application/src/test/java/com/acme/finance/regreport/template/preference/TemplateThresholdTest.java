package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateThresholdTest {
    @Test
    void startsInRequested() {
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("code-799", "name-46");
        assertEquals(TemplateThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("code-799", "name-46");
        try {
            item.moveTo(TemplateThresholdStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateThresholdStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("code-799", "name-46");
        item.setStatus(TemplateThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateThresholdStatus.REQUESTED), "move");
    }
}
