package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictNavDigestTest {
    @Test
    void startsInNew() {
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("code-739", "label-516");
        assertEquals(StrictNavDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("code-739", "label-516");
        try {
            item.moveTo(StrictNavDigestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictNavDigestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("code-739", "label-516");
        item.setStatus(StrictNavDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictNavDigestStatus.NEW), "move");
    }
}
