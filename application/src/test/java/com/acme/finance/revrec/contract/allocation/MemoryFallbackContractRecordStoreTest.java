package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackContractRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackContractRecordStore store = FallbackContractRecordStores.newMemoryFallbackContractRecordStore();
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        store.save(item);
        FallbackContractRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
