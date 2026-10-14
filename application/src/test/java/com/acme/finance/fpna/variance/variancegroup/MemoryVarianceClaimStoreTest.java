package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceClaimStore store = VarianceClaimStores.newMemoryVarianceClaimStore();
        VarianceClaim item = VarianceClaims.newVarianceClaim("code-629", "label-559");
        store.save(item);
        VarianceClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
