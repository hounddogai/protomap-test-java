package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredRenewalGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredRenewalGroupStore store = TieredRenewalGroupStores.newMemoryTieredRenewalGroupStore();
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        store.save(item);
        TieredRenewalGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
