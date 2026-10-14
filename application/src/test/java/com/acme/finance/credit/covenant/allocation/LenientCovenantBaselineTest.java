package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCovenantBaselineTest {
    @Test
    void startsInNew() {
        LenientCovenantBaseline item = LenientCovenantBaselines.newLenientCovenantBaseline("code-818", "name-919");
        assertEquals(LenientCovenantBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LenientCovenantBaseline item = LenientCovenantBaselines.newLenientCovenantBaseline("code-818", "name-919");
        try {
            item.moveTo(LenientCovenantBaselineStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCovenantBaselineStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientCovenantBaseline item = LenientCovenantBaselines.newLenientCovenantBaseline("code-818", "name-919");
        item.setStatus(LenientCovenantBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCovenantBaselineStatus.NEW), "move");
    }
}
