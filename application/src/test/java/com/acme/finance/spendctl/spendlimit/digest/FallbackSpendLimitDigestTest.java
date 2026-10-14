package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestTest {
    @Test
    void startsInRequested() {
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("code-62", "name-561");
        assertEquals(FallbackSpendLimitDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("code-62", "name-561");
        try {
            item.moveTo(FallbackSpendLimitDigestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackSpendLimitDigestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("code-62", "name-561");
        item.setStatus(FallbackSpendLimitDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackSpendLimitDigestStatus.REQUESTED), "move");
    }
}
