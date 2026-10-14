package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingNavWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingNavWindowStore store = RollingNavWindowStores.newMemoryRollingNavWindowStore();
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("code-480", "title-569");
        store.save(item);
        RollingNavWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
