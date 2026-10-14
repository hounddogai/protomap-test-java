package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPreferenceTest {
    @Test
    void startsInIdle() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-864", "label-850");
        assertEquals(AllocationPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-864", "label-850");
        try {
            item.moveTo(AllocationPreferenceStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationPreferenceStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-864", "label-850");
        item.setStatus(AllocationPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationPreferenceStatus.IDLE), "move");
    }
}
