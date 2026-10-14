package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNavRuleTest {
    @Test
    void startsInDraft() {
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("code-83", "label-939");
        assertEquals(FallbackNavRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("code-83", "label-939");
        try {
            item.moveTo(FallbackNavRuleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackNavRuleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("code-83", "label-939");
        item.setStatus(FallbackNavRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackNavRuleStatus.DRAFT), "move");
    }
}
