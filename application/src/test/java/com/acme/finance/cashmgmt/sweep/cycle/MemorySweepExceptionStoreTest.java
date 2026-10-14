package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepExceptionStore store = SweepExceptionStores.newMemorySweepExceptionStore();
        SweepException item = SweepExceptions.newSweepException("code-34", "name-525");
        store.save(item);
        SweepException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
