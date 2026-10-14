package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackFundGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackFundGroupStore store = FallbackFundGroupStores.newMemoryFallbackFundGroupStore();
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("code-245", "title-851");
        store.save(item);
        FallbackFundGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
