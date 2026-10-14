package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavRuleTest {
    @Test
    void startsInDraft() {
        TieredNavRule item = TieredNavRules.newTieredNavRule("code-967", "title-894");
        assertEquals(TieredNavRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TieredNavRule item = TieredNavRules.newTieredNavRule("code-967", "title-894");
        try {
            item.moveTo(TieredNavRuleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredNavRuleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredNavRule item = TieredNavRules.newTieredNavRule("code-967", "title-894");
        item.setStatus(TieredNavRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredNavRuleStatus.DRAFT), "move");
    }
}
