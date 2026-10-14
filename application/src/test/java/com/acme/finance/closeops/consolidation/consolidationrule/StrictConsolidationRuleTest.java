package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationRuleTest {
    @Test
    void startsInRequested() {
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("code-244", "title-196");
        assertEquals(StrictConsolidationRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("code-244", "title-196");
        try {
            item.moveTo(StrictConsolidationRuleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictConsolidationRuleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("code-244", "title-196");
        item.setStatus(StrictConsolidationRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictConsolidationRuleStatus.REQUESTED), "move");
    }
}
