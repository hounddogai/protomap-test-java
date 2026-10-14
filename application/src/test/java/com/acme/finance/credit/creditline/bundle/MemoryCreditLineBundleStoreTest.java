package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineBundleStore store = CreditLineBundleStores.newMemoryCreditLineBundleStore();
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        store.save(item);
        CreditLineBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
