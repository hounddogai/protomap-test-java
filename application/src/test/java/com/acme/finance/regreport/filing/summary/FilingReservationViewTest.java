package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingReservation item = FilingReservations.newFilingReservation("code-137", "title-860");
        FilingReservationView view = FilingReservationViews.toFilingReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingReservationViews.toFilingReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
