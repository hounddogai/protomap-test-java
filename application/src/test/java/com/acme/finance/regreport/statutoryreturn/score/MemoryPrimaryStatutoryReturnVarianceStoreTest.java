package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryStatutoryReturnVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryStatutoryReturnVarianceStore store = PrimaryStatutoryReturnVarianceStores.newMemoryPrimaryStatutoryReturnVarianceStore();
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("code-224", "label-774");
        store.save(item);
        PrimaryStatutoryReturnVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
