package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAllocationBundleTest {
    @Test
    void startsInDraft() {
        LenientAllocationBundle item = LenientAllocationBundles.newLenientAllocationBundle("code-215", "title-809");
        assertEquals(LenientAllocationBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LenientAllocationBundle item = LenientAllocationBundles.newLenientAllocationBundle("code-215", "title-809");
        try {
            item.moveTo(LenientAllocationBundleStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientAllocationBundleStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientAllocationBundle item = LenientAllocationBundles.newLenientAllocationBundle("code-215", "title-809");
        item.setStatus(LenientAllocationBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientAllocationBundleStatus.DRAFT), "move");
    }
}
