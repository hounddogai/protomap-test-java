package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateMappingTest {
    @Test
    void startsInRequested() {
        TemplateMapping item = TemplateMappings.newTemplateMapping("code-104", "name-747");
        assertEquals(TemplateMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TemplateMapping item = TemplateMappings.newTemplateMapping("code-104", "name-747");
        try {
            item.moveTo(TemplateMappingStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateMappingStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateMapping item = TemplateMappings.newTemplateMapping("code-104", "name-747");
        item.setStatus(TemplateMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateMappingStatus.REQUESTED), "move");
    }
}
