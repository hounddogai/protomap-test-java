package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingProvisionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingProvisionAssignmentStore store = RollingProvisionAssignmentStores.newMemoryRollingProvisionAssignmentStore();
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("code-586", "title-189");
        store.save(item);
        RollingProvisionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
