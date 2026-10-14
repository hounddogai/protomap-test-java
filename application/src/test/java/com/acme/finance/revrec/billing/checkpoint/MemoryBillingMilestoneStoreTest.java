package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingMilestoneStore store = BillingMilestoneStores.newMemoryBillingMilestoneStore();
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        store.save(item);
        BillingMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
