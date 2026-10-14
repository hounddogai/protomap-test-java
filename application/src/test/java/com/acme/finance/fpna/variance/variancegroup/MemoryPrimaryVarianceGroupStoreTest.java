package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVarianceGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVarianceGroupStore store = PrimaryVarianceGroupStores.newMemoryPrimaryVarianceGroupStore();
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("code-303", "title-668");
        store.save(item);
        PrimaryVarianceGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
