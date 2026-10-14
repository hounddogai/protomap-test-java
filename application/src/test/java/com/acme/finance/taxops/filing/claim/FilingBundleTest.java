package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBundleTest {
    @Test
    void startsInRequested() {
        FilingBundle item = FilingBundles.newFilingBundle("code-80", "label-373");
        assertEquals(FilingBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingBundle item = FilingBundles.newFilingBundle("code-80", "label-373");
        try {
            item.moveTo(FilingBundleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingBundleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingBundle item = FilingBundles.newFilingBundle("code-80", "label-373");
        item.setStatus(FilingBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingBundleStatus.REQUESTED), "move");
    }
}
