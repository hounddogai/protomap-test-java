package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplatePolicyTest {
    @Test
    void startsInPlanned() {
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        assertEquals(TemplatePolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        try {
            item.moveTo(TemplatePolicyStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplatePolicyStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        item.setStatus(TemplatePolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplatePolicyStatus.PLANNED), "move");
    }
}
