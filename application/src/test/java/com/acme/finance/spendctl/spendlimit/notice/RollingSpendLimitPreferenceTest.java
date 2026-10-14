package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSpendLimitPreferenceTest {
    @Test
    void startsInDraft() {
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("code-428", "label-367");
        assertEquals(RollingSpendLimitPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("code-428", "label-367");
        try {
            item.moveTo(RollingSpendLimitPreferenceStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSpendLimitPreferenceStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("code-428", "label-367");
        item.setStatus(RollingSpendLimitPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSpendLimitPreferenceStatus.DRAFT), "move");
    }
}
