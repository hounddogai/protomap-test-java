package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnVarianceStore store = StatutoryReturnVarianceStores.newMemoryStatutoryReturnVarianceStore();
        StatutoryReturnVariance item = StatutoryReturnVariances.newStatutoryReturnVariance("code-586", "label-352");
        store.save(item);
        StatutoryReturnVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
