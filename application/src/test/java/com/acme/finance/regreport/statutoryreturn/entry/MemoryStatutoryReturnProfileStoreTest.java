package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnProfileStore store = StatutoryReturnProfileStores.newMemoryStatutoryReturnProfileStore();
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        store.save(item);
        StatutoryReturnProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
