package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineWindowStore store = CreditLineWindowStores.newMemoryCreditLineWindowStore();
        CreditLineWindow item = CreditLineWindows.newCreditLineWindow("code-351", "name-986");
        store.save(item);
        CreditLineWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
