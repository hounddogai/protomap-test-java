package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRuleTest {
    @Test
    void startsInProposed() {
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        assertEquals(EliminationRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        try {
            item.moveTo(EliminationRuleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationRuleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        item.setStatus(EliminationRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationRuleStatus.PROPOSED), "move");
    }
}
