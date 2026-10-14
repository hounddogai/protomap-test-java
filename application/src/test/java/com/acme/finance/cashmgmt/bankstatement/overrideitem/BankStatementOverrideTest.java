package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementOverrideTest {
    @Test
    void startsInOpen() {
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("code-702", "name-716");
        assertEquals(BankStatementOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("code-702", "name-716");
        try {
            item.moveTo(BankStatementOverrideStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementOverrideStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("code-702", "name-716");
        item.setStatus(BankStatementOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementOverrideStatus.OPEN), "move");
    }
}
