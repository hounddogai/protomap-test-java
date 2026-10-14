package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingEntryStore store = WithholdingEntryStores.newMemoryWithholdingEntryStore();
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("code-752", "label-892");
        store.save(item);
        WithholdingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
