package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceTargetStore store = StandalonePriceTargetStores.newMemoryStandalonePriceTargetStore();
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("code-709", "title-20");
        store.save(item);
        StandalonePriceTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
