package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTemplateTest {
    @Test
    void startsInCreated() {
        FilingTemplate item = FilingTemplates.newFilingTemplate("code-744", "title-246");
        assertEquals(FilingTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FilingTemplate item = FilingTemplates.newFilingTemplate("code-744", "title-246");
        try {
            item.moveTo(FilingTemplateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingTemplateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingTemplate item = FilingTemplates.newFilingTemplate("code-744", "title-246");
        item.setStatus(FilingTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingTemplateStatus.CREATED), "move");
    }
}
