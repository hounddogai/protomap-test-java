package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledRenewalRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledRenewalRollupStore store = ScheduledRenewalRollupStores.newMemoryScheduledRenewalRollupStore();
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        store.save(item);
        ScheduledRenewalRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
