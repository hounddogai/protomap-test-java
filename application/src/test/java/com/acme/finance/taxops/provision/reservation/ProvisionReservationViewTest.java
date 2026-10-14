package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("code-858", "label-289");
        ProvisionReservationView view = ProvisionReservationViews.toProvisionReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionReservationViews.toProvisionReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
