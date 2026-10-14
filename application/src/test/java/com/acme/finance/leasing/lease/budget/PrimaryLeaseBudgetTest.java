package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetTest {
    @Test
    void startsInRequested() {
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("code-308", "title-48");
        assertEquals(PrimaryLeaseBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("code-308", "title-48");
        try {
            item.moveTo(PrimaryLeaseBudgetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryLeaseBudgetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("code-308", "title-48");
        item.setStatus(PrimaryLeaseBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryLeaseBudgetStatus.REQUESTED), "move");
    }
}
