package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCreditLineWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCreditLineWindowStore store = PrimaryCreditLineWindowStores.newMemoryPrimaryCreditLineWindowStore();
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        store.save(item);
        PrimaryCreditLineWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
