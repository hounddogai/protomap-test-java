package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationTierStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationTierStore store = AmortizationTierStores.newMemoryAmortizationTierStore();
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        store.save(item);
        AmortizationTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
