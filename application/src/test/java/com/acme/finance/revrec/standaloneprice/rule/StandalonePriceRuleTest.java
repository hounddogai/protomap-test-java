package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceRuleTest {
    @Test
    void startsInDraft() {
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("code-665", "title-798");
        assertEquals(StandalonePriceRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("code-665", "title-798");
        try {
            item.moveTo(StandalonePriceRuleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceRuleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("code-665", "title-798");
        item.setStatus(StandalonePriceRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceRuleStatus.DRAFT), "move");
    }
}
