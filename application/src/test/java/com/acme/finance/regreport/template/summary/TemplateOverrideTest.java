package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateOverrideTest {
    @Test
    void startsInCreated() {
        TemplateOverride item = TemplateOverrides.newTemplateOverride("code-510", "label-24");
        assertEquals(TemplateOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TemplateOverride item = TemplateOverrides.newTemplateOverride("code-510", "label-24");
        try {
            item.moveTo(TemplateOverrideStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateOverrideStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplateOverride item = TemplateOverrides.newTemplateOverride("code-510", "label-24");
        item.setStatus(TemplateOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateOverrideStatus.CREATED), "move");
    }
}
