package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualAccrualWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualAccrualWindowStore store = ManualAccrualWindowStores.newMemoryManualAccrualWindowStore();
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("code-638", "label-834");
        store.save(item);
        ManualAccrualWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
