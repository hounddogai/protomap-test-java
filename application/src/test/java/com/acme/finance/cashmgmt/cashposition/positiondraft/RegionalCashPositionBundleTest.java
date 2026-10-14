package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCashPositionBundleTest {
    @Test
    void startsInOpen() {
        RegionalCashPositionBundle item = RegionalCashPositionBundles.newRegionalCashPositionBundle("code-252", "name-846");
        assertEquals(RegionalCashPositionBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RegionalCashPositionBundle item = RegionalCashPositionBundles.newRegionalCashPositionBundle("code-252", "name-846");
        try {
            item.moveTo(RegionalCashPositionBundleStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCashPositionBundleStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalCashPositionBundle item = RegionalCashPositionBundles.newRegionalCashPositionBundle("code-252", "name-846");
        item.setStatus(RegionalCashPositionBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCashPositionBundleStatus.OPEN), "move");
    }
}
