package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnClaimStore store = StatutoryReturnClaimStores.newMemoryStatutoryReturnClaimStore();
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        store.save(item);
        StatutoryReturnClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
