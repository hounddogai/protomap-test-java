package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionBudgetTest {
    @Test
    void startsInOpen() {
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        assertEquals(ProvisionBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        try {
            item.moveTo(ProvisionBudgetStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionBudgetStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        item.setStatus(ProvisionBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionBudgetStatus.OPEN), "move");
    }
}
