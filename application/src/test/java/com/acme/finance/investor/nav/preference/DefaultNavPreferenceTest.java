package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNavPreferenceTest {
    @Test
    void startsInCreated() {
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("code-927", "label-703");
        assertEquals(DefaultNavPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("code-927", "label-703");
        try {
            item.moveTo(DefaultNavPreferenceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultNavPreferenceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("code-927", "label-703");
        item.setStatus(DefaultNavPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultNavPreferenceStatus.CREATED), "move");
    }
}
