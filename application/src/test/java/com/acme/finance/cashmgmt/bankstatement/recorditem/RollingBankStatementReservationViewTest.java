package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingBankStatementReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("code-488", "name-513");
        RollingBankStatementReservationView view = RollingBankStatementReservationViews.toRollingBankStatementReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingBankStatementReservationViews.toRollingBankStatementReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
