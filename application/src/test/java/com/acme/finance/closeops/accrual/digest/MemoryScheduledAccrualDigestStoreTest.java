package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledAccrualDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledAccrualDigestStore store = ScheduledAccrualDigestStores.newMemoryScheduledAccrualDigestStore();
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("code-338", "label-143");
        store.save(item);
        ScheduledAccrualDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
