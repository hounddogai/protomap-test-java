package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualWindowStore store = AccrualWindowStores.newMemoryAccrualWindowStore();
        AccrualWindow item = AccrualWindows.newAccrualWindow("code-344", "title-906");
        store.save(item);
        AccrualWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
