package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementMilestoneTest {
    @Test
    void startsInCreated() {
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("code-931", "title-890");
        assertEquals(BankStatementMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("code-931", "title-890");
        try {
            item.moveTo(BankStatementMilestoneStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementMilestoneStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("code-931", "title-890");
        item.setStatus(BankStatementMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementMilestoneStatus.CREATED), "move");
    }
}
