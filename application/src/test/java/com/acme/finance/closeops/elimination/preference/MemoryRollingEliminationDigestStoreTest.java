package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingEliminationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingEliminationDigestStore store = RollingEliminationDigestStores.newMemoryRollingEliminationDigestStore();
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("code-609", "title-868");
        store.save(item);
        RollingEliminationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
