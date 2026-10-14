package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachEntryStore store = LimitBreachEntryStores.newMemoryLimitBreachEntryStore();
        LimitBreachEntry item = LimitBreachEntries.newLimitBreachEntry("code-123", "name-879");
        store.save(item);
        LimitBreachEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
