package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredTaxLotReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("code-617", "title-475");
        TieredTaxLotReservationView view = TieredTaxLotReservationViews.toTieredTaxLotReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredTaxLotReservationViews.toTieredTaxLotReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
