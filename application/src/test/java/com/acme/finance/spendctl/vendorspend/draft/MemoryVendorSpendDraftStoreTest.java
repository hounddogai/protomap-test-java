package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendDraftStore store = VendorSpendDraftStores.newMemoryVendorSpendDraftStore();
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("code-800", "title-397");
        store.save(item);
        VendorSpendDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
