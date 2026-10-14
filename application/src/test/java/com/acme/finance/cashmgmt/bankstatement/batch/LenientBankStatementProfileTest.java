package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientBankStatementProfileTest {
    @Test
    void startsInOpen() {
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("code-990", "name-798");
        assertEquals(LenientBankStatementProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("code-990", "name-798");
        try {
            item.moveTo(LenientBankStatementProfileStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientBankStatementProfileStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("code-990", "name-798");
        item.setStatus(LenientBankStatementProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientBankStatementProfileStatus.OPEN), "move");
    }
}
