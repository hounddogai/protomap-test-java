package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalBillingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalBillingEstimateStore store = RegionalBillingEstimateStores.newMemoryRegionalBillingEstimateStore();
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("code-239", "label-415");
        store.save(item);
        RegionalBillingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
