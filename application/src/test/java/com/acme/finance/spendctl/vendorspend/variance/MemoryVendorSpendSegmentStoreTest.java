package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendSegmentStore store = VendorSpendSegmentStores.newMemoryVendorSpendSegmentStore();
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("code-394", "label-112");
        store.save(item);
        VendorSpendSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
