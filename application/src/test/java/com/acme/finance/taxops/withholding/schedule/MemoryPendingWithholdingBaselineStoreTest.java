package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingWithholdingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingWithholdingBaselineStore store = PendingWithholdingBaselineStores.newMemoryPendingWithholdingBaselineStore();
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("code-877", "title-464");
        store.save(item);
        PendingWithholdingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
