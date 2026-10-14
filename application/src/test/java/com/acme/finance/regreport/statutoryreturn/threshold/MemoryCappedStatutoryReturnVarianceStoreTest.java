package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedStatutoryReturnVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedStatutoryReturnVarianceStore store = CappedStatutoryReturnVarianceStores.newMemoryCappedStatutoryReturnVarianceStore();
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        store.save(item);
        CappedStatutoryReturnVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
