package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachRecordTest {
    @Test
    void startsInOpen() {
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        assertEquals(ManualPolicyBreachRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        try {
            item.moveTo(ManualPolicyBreachRecordStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPolicyBreachRecordStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        item.setStatus(ManualPolicyBreachRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPolicyBreachRecordStatus.OPEN), "move");
    }
}
