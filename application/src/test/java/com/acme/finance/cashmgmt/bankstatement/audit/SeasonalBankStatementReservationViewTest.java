package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("code-74", "title-72");
        SeasonalBankStatementReservationView view = SeasonalBankStatementReservationViews.toSeasonalBankStatementReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalBankStatementReservationViews.toSeasonalBankStatementReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
