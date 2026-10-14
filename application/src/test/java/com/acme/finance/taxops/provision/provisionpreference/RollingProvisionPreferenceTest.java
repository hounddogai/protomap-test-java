package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceTest {
    @Test
    void startsInCreated() {
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        assertEquals(RollingProvisionPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        try {
            item.moveTo(RollingProvisionPreferenceStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingProvisionPreferenceStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        item.setStatus(RollingProvisionPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingProvisionPreferenceStatus.CREATED), "move");
    }
}
