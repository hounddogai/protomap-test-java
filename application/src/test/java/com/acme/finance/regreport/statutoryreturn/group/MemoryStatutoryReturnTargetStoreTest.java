package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnTargetStore store = StatutoryReturnTargetStores.newMemoryStatutoryReturnTargetStore();
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        store.save(item);
        StatutoryReturnTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
