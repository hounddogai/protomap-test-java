package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAccrualDigestTest {
    @Test
    void startsInOpen() {
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        assertEquals(LenientAccrualDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        try {
            item.moveTo(LenientAccrualDigestStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientAccrualDigestStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        item.setStatus(LenientAccrualDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientAccrualDigestStatus.OPEN), "move");
    }
}
