package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationBundleStore store = AmortizationBundleStores.newMemoryAmortizationBundleStore();
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("code-650", "name-445");
        store.save(item);
        AmortizationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
