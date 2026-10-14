package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallTargetStore store = CapitalCallTargetStores.newMemoryCapitalCallTargetStore();
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        store.save(item);
        CapitalCallTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
