package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTaxReturnOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTaxReturnOverrideStore store = StrictTaxReturnOverrideStores.newMemoryStrictTaxReturnOverrideStore();
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("code-762", "label-823");
        store.save(item);
        StrictTaxReturnOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
