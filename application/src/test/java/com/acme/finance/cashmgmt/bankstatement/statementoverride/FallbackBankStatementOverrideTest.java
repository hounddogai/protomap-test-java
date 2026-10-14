package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideTest {
    @Test
    void startsInOpen() {
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("code-12", "name-785");
        assertEquals(FallbackBankStatementOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("code-12", "name-785");
        try {
            item.moveTo(FallbackBankStatementOverrideStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackBankStatementOverrideStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("code-12", "name-785");
        item.setStatus(FallbackBankStatementOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackBankStatementOverrideStatus.OPEN), "move");
    }
}
