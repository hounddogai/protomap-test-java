package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualMappingStore store = AccrualMappingStores.newMemoryAccrualMappingStore();
        AccrualMapping item = AccrualMappings.newAccrualMapping("code-132", "label-445");
        store.save(item);
        AccrualMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
