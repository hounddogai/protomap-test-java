package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendRecordStore store = VendorSpendRecordStores.newMemoryVendorSpendRecordStore();
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("code-180", "title-661");
        store.save(item);
        VendorSpendRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
