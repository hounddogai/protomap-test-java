package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRuleTest {
    @Test
    void startsInRequested() {
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("code-404", "label-743");
        assertEquals(ConsolidationRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("code-404", "label-743");
        try {
            item.moveTo(ConsolidationRuleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationRuleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("code-404", "label-743");
        item.setStatus(ConsolidationRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationRuleStatus.REQUESTED), "move");
    }
}
