package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUsePreferenceTest {
    @Test
    void startsInNew() {
        RightOfUsePreference item = RightOfUsePreferences.newRightOfUsePreference("code-406", "name-603");
        assertEquals(RightOfUsePreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RightOfUsePreference item = RightOfUsePreferences.newRightOfUsePreference("code-406", "name-603");
        try {
            item.moveTo(RightOfUsePreferenceStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUsePreferenceStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RightOfUsePreference item = RightOfUsePreferences.newRightOfUsePreference("code-406", "name-603");
        item.setStatus(RightOfUsePreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUsePreferenceStatus.NEW), "move");
    }
}
