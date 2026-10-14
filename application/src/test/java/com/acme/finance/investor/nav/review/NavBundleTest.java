package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBundleTest {
    @Test
    void startsInRequested() {
        NavBundle item = NavBundles.newNavBundle("code-201", "name-857");
        assertEquals(NavBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        NavBundle item = NavBundles.newNavBundle("code-201", "name-857");
        try {
            item.moveTo(NavBundleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavBundleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavBundle item = NavBundles.newNavBundle("code-201", "name-857");
        item.setStatus(NavBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavBundleStatus.REQUESTED), "move");
    }
}
