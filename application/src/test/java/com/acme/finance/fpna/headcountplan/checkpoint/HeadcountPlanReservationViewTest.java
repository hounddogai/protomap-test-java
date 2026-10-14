package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("code-971", "label-720");
        HeadcountPlanReservationView view = HeadcountPlanReservationViews.toHeadcountPlanReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanReservationViews.toHeadcountPlanReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
