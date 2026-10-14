package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredVariancePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredVariancePolicyStore store = TieredVariancePolicyStores.newMemoryTieredVariancePolicyStore();
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("code-486", "label-517");
        store.save(item);
        TieredVariancePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
