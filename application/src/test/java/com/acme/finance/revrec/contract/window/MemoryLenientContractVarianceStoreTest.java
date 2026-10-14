package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientContractVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientContractVarianceStore store = LenientContractVarianceStores.newMemoryLenientContractVarianceStore();
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        store.save(item);
        LenientContractVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
