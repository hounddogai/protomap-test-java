package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualAmortizationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualAmortizationBundleStore store = ManualAmortizationBundleStores.newMemoryManualAmortizationBundleStore();
        ManualAmortizationBundle item = ManualAmortizationBundles.newManualAmortizationBundle("code-85", "title-309");
        store.save(item);
        ManualAmortizationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
