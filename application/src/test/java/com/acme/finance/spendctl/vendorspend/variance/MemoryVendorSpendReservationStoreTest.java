package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendReservationStore store = VendorSpendReservationStores.newMemoryVendorSpendReservationStore();
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        store.save(item);
        VendorSpendReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
