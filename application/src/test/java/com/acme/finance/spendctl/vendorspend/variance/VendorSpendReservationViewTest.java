package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        VendorSpendReservationView view = VendorSpendReservationViews.toVendorSpendReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendReservationViews.toVendorSpendReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
