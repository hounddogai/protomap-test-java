package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionRuleTest {
    @Test
    void startsInCreated() {
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("code-805", "title-46");
        assertEquals(LenientCashPositionRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("code-805", "title-46");
        try {
            item.moveTo(LenientCashPositionRuleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCashPositionRuleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("code-805", "title-46");
        item.setStatus(LenientCashPositionRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCashPositionRuleStatus.CREATED), "move");
    }
}
