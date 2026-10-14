package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("code-339", "title-259");
        CommitmentReservationView view = CommitmentReservationViews.toCommitmentReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentReservationViews.toCommitmentReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
