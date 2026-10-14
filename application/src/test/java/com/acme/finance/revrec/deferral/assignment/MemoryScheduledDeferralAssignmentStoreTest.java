package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledDeferralAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledDeferralAssignmentStore store = ScheduledDeferralAssignmentStores.newMemoryScheduledDeferralAssignmentStore();
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("code-736", "title-495");
        store.save(item);
        ScheduledDeferralAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
