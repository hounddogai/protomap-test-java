package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientContractReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("code-982", "name-396");
        LenientContractReservationView view = LenientContractReservationViews.toLenientContractReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientContractReservationViews.toLenientContractReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
