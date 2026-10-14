package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        BankStatementReservationView view = BankStatementReservationViews.toBankStatementReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementReservationViews.toBankStatementReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
