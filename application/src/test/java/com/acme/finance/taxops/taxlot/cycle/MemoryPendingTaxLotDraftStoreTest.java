package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTaxLotDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTaxLotDraftStore store = PendingTaxLotDraftStores.newMemoryPendingTaxLotDraftStore();
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        store.save(item);
        PendingTaxLotDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
