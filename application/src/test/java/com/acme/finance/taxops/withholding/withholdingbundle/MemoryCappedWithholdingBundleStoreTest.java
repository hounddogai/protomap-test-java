package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedWithholdingBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedWithholdingBundleStore store = CappedWithholdingBundleStores.newMemoryCappedWithholdingBundleStore();
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("code-911", "label-299");
        store.save(item);
        CappedWithholdingBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
