package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledBillingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledBillingThresholdStore store = ScheduledBillingThresholdStores.newMemoryScheduledBillingThresholdStore();
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("code-861", "title-472");
        store.save(item);
        ScheduledBillingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
