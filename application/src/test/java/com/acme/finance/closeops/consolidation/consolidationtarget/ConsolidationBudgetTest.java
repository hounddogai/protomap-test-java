package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationBudgetTest {
    @Test
    void startsInProposed() {
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("code-939", "name-415");
        assertEquals(ConsolidationBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("code-939", "name-415");
        try {
            item.moveTo(ConsolidationBudgetStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationBudgetStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("code-939", "name-415");
        item.setStatus(ConsolidationBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationBudgetStatus.PROPOSED), "move");
    }
}
