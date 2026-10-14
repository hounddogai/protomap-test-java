package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseWindowStore store = PeriodCloseWindowStores.newMemoryPeriodCloseWindowStore();
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("code-779", "name-96");
        store.save(item);
        PeriodCloseWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
