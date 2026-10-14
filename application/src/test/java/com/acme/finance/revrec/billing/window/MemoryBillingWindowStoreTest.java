package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingWindowStore store = BillingWindowStores.newMemoryBillingWindowStore();
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        store.save(item);
        BillingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
