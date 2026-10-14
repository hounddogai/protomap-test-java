package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRuleTest {
    @Test
    void startsInNew() {
        CashPositionRule item = CashPositionRules.newCashPositionRule("code-717", "name-414");
        assertEquals(CashPositionRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CashPositionRule item = CashPositionRules.newCashPositionRule("code-717", "name-414");
        try {
            item.moveTo(CashPositionRuleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionRuleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CashPositionRule item = CashPositionRules.newCashPositionRule("code-717", "name-414");
        item.setStatus(CashPositionRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionRuleStatus.NEW), "move");
    }
}
