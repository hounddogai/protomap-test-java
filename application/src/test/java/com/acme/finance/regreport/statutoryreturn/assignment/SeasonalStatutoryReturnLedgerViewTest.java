package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        SeasonalStatutoryReturnLedgerView view = SeasonalStatutoryReturnLedgerViews.toSeasonalStatutoryReturnLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalStatutoryReturnLedgerViews.toSeasonalStatutoryReturnLedgerViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
