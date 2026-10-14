package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralMappingStore store = DeferralMappingStores.newMemoryDeferralMappingStore();
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        store.save(item);
        DeferralMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
