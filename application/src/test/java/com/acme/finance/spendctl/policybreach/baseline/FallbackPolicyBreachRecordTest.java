package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordTest {
    @Test
    void startsInOpen() {
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("code-999", "title-286");
        assertEquals(FallbackPolicyBreachRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("code-999", "title-286");
        try {
            item.moveTo(FallbackPolicyBreachRecordStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPolicyBreachRecordStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("code-999", "title-286");
        item.setStatus(FallbackPolicyBreachRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPolicyBreachRecordStatus.OPEN), "move");
    }
}
