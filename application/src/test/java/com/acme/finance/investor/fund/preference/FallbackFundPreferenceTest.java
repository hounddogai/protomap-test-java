package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFundPreferenceTest {
    @Test
    void startsInNew() {
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        assertEquals(FallbackFundPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        try {
            item.moveTo(FallbackFundPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackFundPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        item.setStatus(FallbackFundPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackFundPreferenceStatus.NEW), "move");
    }
}
