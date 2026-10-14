package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnRuleTest {
    @Test
    void startsInNew() {
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        assertEquals(StatutoryReturnRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        try {
            item.moveTo(StatutoryReturnRuleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnRuleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        item.setStatus(StatutoryReturnRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnRuleStatus.NEW), "move");
    }
}
