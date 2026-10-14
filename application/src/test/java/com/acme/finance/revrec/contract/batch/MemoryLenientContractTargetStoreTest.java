package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientContractTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientContractTargetStore store = LenientContractTargetStores.newMemoryLenientContractTargetStore();
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("code-301", "name-720");
        store.save(item);
        LenientContractTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
