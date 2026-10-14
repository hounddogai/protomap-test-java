package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPreferenceTest {
    @Test
    void startsInDraft() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-397", "title-368");
        assertEquals(AllocationPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-397", "title-368");
        try {
            item.moveTo(AllocationPreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationPreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-397", "title-368");
        item.setStatus(AllocationPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationPreferenceStatus.DRAFT), "move");
    }
}
