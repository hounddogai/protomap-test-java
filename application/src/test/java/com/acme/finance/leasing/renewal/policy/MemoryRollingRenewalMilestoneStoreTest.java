package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRenewalMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRenewalMilestoneStore store = RollingRenewalMilestoneStores.newMemoryRollingRenewalMilestoneStore();
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("code-570", "name-351");
        store.save(item);
        RollingRenewalMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
