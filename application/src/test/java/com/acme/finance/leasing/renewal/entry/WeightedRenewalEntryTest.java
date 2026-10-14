package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalEntryTest {
    @Test
    void startsInProposed() {
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        assertEquals(WeightedRenewalEntryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        try {
            item.moveTo(WeightedRenewalEntryStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRenewalEntryStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        item.setStatus(WeightedRenewalEntryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRenewalEntryStatus.PROPOSED), "move");
    }
}
