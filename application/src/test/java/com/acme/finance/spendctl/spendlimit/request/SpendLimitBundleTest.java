package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitBundleTest {
    @Test
    void startsInDraft() {
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("code-144", "title-590");
        assertEquals(SpendLimitBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("code-144", "title-590");
        try {
            item.moveTo(SpendLimitBundleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitBundleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("code-144", "title-590");
        item.setStatus(SpendLimitBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitBundleStatus.DRAFT), "move");
    }
}
