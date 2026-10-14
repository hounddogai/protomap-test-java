package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedBillingGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedBillingGroupStore store = BatchedBillingGroupStores.newMemoryBatchedBillingGroupStore();
        BatchedBillingGroup item = BatchedBillingGroups.newBatchedBillingGroup("code-117", "label-172");
        store.save(item);
        BatchedBillingGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
