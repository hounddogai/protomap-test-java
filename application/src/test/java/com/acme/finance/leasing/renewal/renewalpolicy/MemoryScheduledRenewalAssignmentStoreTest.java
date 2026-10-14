package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledRenewalAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledRenewalAssignmentStore store = ScheduledRenewalAssignmentStores.newMemoryScheduledRenewalAssignmentStore();
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        store.save(item);
        ScheduledRenewalAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
