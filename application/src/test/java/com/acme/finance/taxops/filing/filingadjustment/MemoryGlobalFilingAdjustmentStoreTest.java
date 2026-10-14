package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFilingAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFilingAdjustmentStore store = GlobalFilingAdjustmentStores.newMemoryGlobalFilingAdjustmentStore();
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("code-925", "title-240");
        store.save(item);
        GlobalFilingAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
