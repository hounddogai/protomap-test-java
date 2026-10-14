package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        TieredPolicyBreachReservationView view = TieredPolicyBreachReservationViews.toTieredPolicyBreachReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPolicyBreachReservationViews.toTieredPolicyBreachReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
