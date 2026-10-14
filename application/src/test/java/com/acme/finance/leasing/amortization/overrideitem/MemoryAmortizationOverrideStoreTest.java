package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationOverrideStore store = AmortizationOverrideStores.newMemoryAmortizationOverrideStore();
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        store.save(item);
        AmortizationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
