package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBundleTest {
    @Test
    void startsInOpen() {
        DriverBundle item = DriverBundles.newDriverBundle("code-752", "label-403");
        assertEquals(DriverBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DriverBundle item = DriverBundles.newDriverBundle("code-752", "label-403");
        try {
            item.moveTo(DriverBundleStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverBundleStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DriverBundle item = DriverBundles.newDriverBundle("code-752", "label-403");
        item.setStatus(DriverBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverBundleStatus.OPEN), "move");
    }
}
