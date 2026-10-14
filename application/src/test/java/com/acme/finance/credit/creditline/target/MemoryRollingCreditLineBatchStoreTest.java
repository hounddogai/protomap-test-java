package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingCreditLineBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingCreditLineBatchStore store = RollingCreditLineBatchStores.newMemoryRollingCreditLineBatchStore();
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("code-121", "label-804");
        store.save(item);
        RollingCreditLineBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
