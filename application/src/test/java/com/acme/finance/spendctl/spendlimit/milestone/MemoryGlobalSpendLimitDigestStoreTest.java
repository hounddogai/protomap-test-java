package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalSpendLimitDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalSpendLimitDigestStore store = GlobalSpendLimitDigestStores.newMemoryGlobalSpendLimitDigestStore();
        GlobalSpendLimitDigest item = GlobalSpendLimitDigests.newGlobalSpendLimitDigest("code-798", "title-660");
        store.save(item);
        GlobalSpendLimitDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
