package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCommitmentScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCommitmentScheduleStore store = PrimaryCommitmentScheduleStores.newMemoryPrimaryCommitmentScheduleStore();
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        store.save(item);
        PrimaryCommitmentSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
