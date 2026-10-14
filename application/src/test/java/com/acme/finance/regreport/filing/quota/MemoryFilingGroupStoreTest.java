package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingGroupStore store = FilingGroupStores.newMemoryFilingGroupStore();
        FilingGroup item = FilingGroups.newFilingGroup("code-210", "title-495");
        store.save(item);
        FilingGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
