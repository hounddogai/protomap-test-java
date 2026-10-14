package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralRollupStore store = DeferralRollupStores.newMemoryDeferralRollupStore();
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        store.save(item);
        DeferralRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
