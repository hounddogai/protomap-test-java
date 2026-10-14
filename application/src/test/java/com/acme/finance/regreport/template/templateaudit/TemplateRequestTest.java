package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateRequestTest {
    @Test
    void startsInCreated() {
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        assertEquals(TemplateRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        try {
            item.moveTo(TemplateRequestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateRequestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        item.setStatus(TemplateRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateRequestStatus.CREATED), "move");
    }
}
