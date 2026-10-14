package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseEstimateStore store = RightOfUseEstimateStores.newMemoryRightOfUseEstimateStore();
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("code-549", "title-804");
        store.save(item);
        RightOfUseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
