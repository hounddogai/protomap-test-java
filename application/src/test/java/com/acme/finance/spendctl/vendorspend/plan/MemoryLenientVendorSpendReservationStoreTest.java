package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientVendorSpendReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientVendorSpendReservationStore store = LenientVendorSpendReservationStores.newMemoryLenientVendorSpendReservationStore();
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("code-908", "label-539");
        store.save(item);
        LenientVendorSpendReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
