package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachBatchStore store = PolicyBreachBatchStores.newMemoryPolicyBreachBatchStore();
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        store.save(item);
        PolicyBreachBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
