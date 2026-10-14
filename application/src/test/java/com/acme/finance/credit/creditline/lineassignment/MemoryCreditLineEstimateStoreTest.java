package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineEstimateStore store = CreditLineEstimateStores.newMemoryCreditLineEstimateStore();
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("code-967", "name-409");
        store.save(item);
        CreditLineEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
