package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavDigestTest {
    @Test
    void startsInOpen() {
        NavDigest item = NavDigests.newNavDigest("code-877", "title-671");
        assertEquals(NavDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        NavDigest item = NavDigests.newNavDigest("code-877", "title-671");
        try {
            item.moveTo(NavDigestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavDigestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        NavDigest item = NavDigests.newNavDigest("code-877", "title-671");
        item.setStatus(NavDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavDigestStatus.OPEN), "move");
    }
}
