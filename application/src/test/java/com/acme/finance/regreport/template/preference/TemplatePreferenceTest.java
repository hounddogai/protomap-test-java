package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplatePreferenceTest {
    @Test
    void startsInCreated() {
        TemplatePreference item = TemplatePreferences.newTemplatePreference("code-295", "title-857");
        assertEquals(TemplatePreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TemplatePreference item = TemplatePreferences.newTemplatePreference("code-295", "title-857");
        try {
            item.moveTo(TemplatePreferenceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplatePreferenceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplatePreference item = TemplatePreferences.newTemplatePreference("code-295", "title-857");
        item.setStatus(TemplatePreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplatePreferenceStatus.CREATED), "move");
    }
}
