package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateClaimTest {
    @Test
    void startsInOpen() {
        TemplateClaim item = TemplateClaims.newTemplateClaim("code-623", "title-439");
        assertEquals(TemplateClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        TemplateClaim item = TemplateClaims.newTemplateClaim("code-623", "title-439");
        try {
            item.moveTo(TemplateClaimStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateClaimStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TemplateClaim item = TemplateClaims.newTemplateClaim("code-623", "title-439");
        item.setStatus(TemplateClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateClaimStatus.OPEN), "move");
    }
}
