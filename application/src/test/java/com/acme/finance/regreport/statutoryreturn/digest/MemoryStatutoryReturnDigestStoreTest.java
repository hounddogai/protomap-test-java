package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnDigestStore store = StatutoryReturnDigestStores.newMemoryStatutoryReturnDigestStore();
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("code-568", "label-537");
        store.save(item);
        StatutoryReturnDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
