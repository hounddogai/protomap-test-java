package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceTest {
    @Test
    void startsInOpen() {
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("code-194", "title-772");
        assertEquals(LegacyRightOfUsePreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("code-194", "title-772");
        try {
            item.moveTo(LegacyRightOfUsePreferenceStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyRightOfUsePreferenceStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("code-194", "title-772");
        item.setStatus(LegacyRightOfUsePreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyRightOfUsePreferenceStatus.OPEN), "move");
    }
}
