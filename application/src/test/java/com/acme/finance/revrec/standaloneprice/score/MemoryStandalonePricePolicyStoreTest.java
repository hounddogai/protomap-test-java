package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePricePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePricePolicyStore store = StandalonePricePolicyStores.newMemoryStandalonePricePolicyStore();
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        store.save(item);
        StandalonePricePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
