package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceTest {
    @Test
    void startsInDraft() {
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("code-977", "name-508");
        assertEquals(DefaultProvisionPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("code-977", "name-508");
        try {
            item.moveTo(DefaultProvisionPreferenceStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultProvisionPreferenceStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("code-977", "name-508");
        item.setStatus(DefaultProvisionPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultProvisionPreferenceStatus.DRAFT), "move");
    }
}
