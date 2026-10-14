package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientFilingWindowTest {
    @Test
    void startsInProposed() {
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("code-142", "title-217");
        assertEquals(LenientFilingWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("code-142", "title-217");
        try {
            item.moveTo(LenientFilingWindowStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientFilingWindowStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("code-142", "title-217");
        item.setStatus(LenientFilingWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientFilingWindowStatus.PROPOSED), "move");
    }
}
