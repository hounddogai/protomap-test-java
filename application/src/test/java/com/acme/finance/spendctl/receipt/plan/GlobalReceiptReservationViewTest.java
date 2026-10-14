package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalReceiptReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        GlobalReceiptReservationView view = GlobalReceiptReservationViews.toGlobalReceiptReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalReceiptReservationViews.toGlobalReceiptReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
