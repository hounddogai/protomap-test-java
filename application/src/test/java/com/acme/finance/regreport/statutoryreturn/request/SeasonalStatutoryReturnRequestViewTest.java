package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("code-925", "title-855");
        SeasonalStatutoryReturnRequestView view = SeasonalStatutoryReturnRequestViews.toSeasonalStatutoryReturnRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalStatutoryReturnRequestViews.toSeasonalStatutoryReturnRequestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
