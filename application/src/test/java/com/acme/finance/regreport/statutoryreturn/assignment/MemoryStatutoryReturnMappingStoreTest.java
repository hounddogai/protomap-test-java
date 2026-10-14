package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnMappingStore store = StatutoryReturnMappingStores.newMemoryStatutoryReturnMappingStore();
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        store.save(item);
        StatutoryReturnMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
