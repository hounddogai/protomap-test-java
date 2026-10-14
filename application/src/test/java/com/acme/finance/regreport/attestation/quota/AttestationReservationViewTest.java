package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        AttestationReservationView view = AttestationReservationViews.toAttestationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationReservationViews.toAttestationReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
