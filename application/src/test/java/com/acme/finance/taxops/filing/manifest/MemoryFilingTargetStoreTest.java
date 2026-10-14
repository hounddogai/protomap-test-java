package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingTargetStore store = FilingTargetStores.newMemoryFilingTargetStore();
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        store.save(item);
        FilingTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
