package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingStandalonePriceTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingStandalonePriceTierStore store = PendingStandalonePriceTierStores.newMemoryPendingStandalonePriceTierStore();
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("code-709", "title-655");
        store.save(item);
        PendingStandalonePriceTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
