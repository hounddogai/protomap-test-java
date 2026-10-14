package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusPreferenceTest {
    @Test
    void startsInCreated() {
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("code-174", "label-683");
        assertEquals(RollingNexusPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("code-174", "label-683");
        try {
            item.moveTo(RollingNexusPreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingNexusPreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("code-174", "label-683");
        item.setStatus(RollingNexusPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingNexusPreferenceStatus.CREATED), "move");
    }
}
