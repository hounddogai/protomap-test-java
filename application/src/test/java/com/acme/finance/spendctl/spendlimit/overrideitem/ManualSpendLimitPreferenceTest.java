package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceTest {
    @Test
    void startsInOpen() {
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("code-643", "title-297");
        assertEquals(ManualSpendLimitPreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("code-643", "title-297");
        try {
            item.moveTo(ManualSpendLimitPreferenceStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualSpendLimitPreferenceStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("code-643", "title-297");
        item.setStatus(ManualSpendLimitPreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualSpendLimitPreferenceStatus.OPEN), "move");
    }
}
