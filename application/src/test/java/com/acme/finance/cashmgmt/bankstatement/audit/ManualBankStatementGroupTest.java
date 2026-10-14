package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementGroupTest {
    @Test
    void startsInRequested() {
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        assertEquals(ManualBankStatementGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        try {
            item.moveTo(ManualBankStatementGroupStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualBankStatementGroupStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        item.setStatus(ManualBankStatementGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualBankStatementGroupStatus.REQUESTED), "move");
    }
}
