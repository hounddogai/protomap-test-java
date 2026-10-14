package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredConsolidationRuleTest {
    @Test
    void startsInPlanned() {
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        assertEquals(TieredConsolidationRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        try {
            item.moveTo(TieredConsolidationRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredConsolidationRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        item.setStatus(TieredConsolidationRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredConsolidationRuleStatus.PLANNED), "move");
    }
}
