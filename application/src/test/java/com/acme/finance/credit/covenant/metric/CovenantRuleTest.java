package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRuleTest {
    @Test
    void startsInProposed() {
        CovenantRule item = CovenantRules.newCovenantRule("code-781", "title-242");
        assertEquals(CovenantRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CovenantRule item = CovenantRules.newCovenantRule("code-781", "title-242");
        try {
            item.moveTo(CovenantRuleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantRuleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CovenantRule item = CovenantRules.newCovenantRule("code-781", "title-242");
        item.setStatus(CovenantRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantRuleStatus.PROPOSED), "move");
    }
}
