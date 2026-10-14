package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedNavGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedNavGroupStore store = CappedNavGroupStores.newMemoryCappedNavGroupStore();
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("code-230", "name-413");
        store.save(item);
        CappedNavGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
