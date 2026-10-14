package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionRequestStore store = DistributionRequestStores.newMemoryDistributionRequestStore();
        DistributionRequest item = DistributionRequests.newDistributionRequest("code-354", "label-27");
        store.save(item);
        DistributionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
