package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("code-28", "name-939");
        SeasonalAttestationReservationView view = SeasonalAttestationReservationViews.toSeasonalAttestationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalAttestationReservationViews.toSeasonalAttestationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
