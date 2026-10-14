package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralGroupStore store = DeferralGroupStores.newMemoryDeferralGroupStore();
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        store.save(item);
        DeferralGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
