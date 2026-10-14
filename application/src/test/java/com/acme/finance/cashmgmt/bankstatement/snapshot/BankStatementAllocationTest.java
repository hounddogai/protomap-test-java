package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAllocationTest {
    @Test
    void startsInCreated() {
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("code-595", "name-930");
        assertEquals(BankStatementAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("code-595", "name-930");
        try {
            item.moveTo(BankStatementAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("code-595", "name-930");
        item.setStatus(BankStatementAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementAllocationStatus.CREATED), "move");
    }
}
