package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDeferralRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDeferralRecordStore store = CappedDeferralRecordStores.newMemoryCappedDeferralRecordStore();
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("code-318", "title-240");
        store.save(item);
        CappedDeferralRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
