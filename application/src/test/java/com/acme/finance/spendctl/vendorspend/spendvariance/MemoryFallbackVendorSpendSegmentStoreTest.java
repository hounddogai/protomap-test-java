package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackVendorSpendSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackVendorSpendSegmentStore store = FallbackVendorSpendSegmentStores.newMemoryFallbackVendorSpendSegmentStore();
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        store.save(item);
        FallbackVendorSpendSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
