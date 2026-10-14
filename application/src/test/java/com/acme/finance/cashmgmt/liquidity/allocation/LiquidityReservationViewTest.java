package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        LiquidityReservationView view = LiquidityReservationViews.toLiquidityReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityReservationViews.toLiquidityReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
