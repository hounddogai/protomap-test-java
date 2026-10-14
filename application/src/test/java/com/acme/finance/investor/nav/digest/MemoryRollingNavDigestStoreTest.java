package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingNavDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingNavDigestStore store = RollingNavDigestStores.newMemoryRollingNavDigestStore();
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        store.save(item);
        RollingNavDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
