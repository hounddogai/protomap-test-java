package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackContractExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackContractExceptionStore store = FallbackContractExceptionStores.newMemoryFallbackContractExceptionStore();
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("code-840", "title-820");
        store.save(item);
        FallbackContractException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
