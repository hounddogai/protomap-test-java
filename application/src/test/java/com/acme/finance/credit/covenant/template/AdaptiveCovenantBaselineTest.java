package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineTest {
    @Test
    void startsInProposed() {
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("code-581", "title-337");
        assertEquals(AdaptiveCovenantBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("code-581", "title-337");
        try {
            item.moveTo(AdaptiveCovenantBaselineStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCovenantBaselineStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("code-581", "title-337");
        item.setStatus(AdaptiveCovenantBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCovenantBaselineStatus.PROPOSED), "move");
    }
}
