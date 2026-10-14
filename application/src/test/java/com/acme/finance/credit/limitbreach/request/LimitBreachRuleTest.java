package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachRuleTest {
    @Test
    void startsInRequested() {
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("code-6", "title-334");
        assertEquals(LimitBreachRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("code-6", "title-334");
        try {
            item.moveTo(LimitBreachRuleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachRuleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("code-6", "title-334");
        item.setStatus(LimitBreachRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachRuleStatus.REQUESTED), "move");
    }
}
