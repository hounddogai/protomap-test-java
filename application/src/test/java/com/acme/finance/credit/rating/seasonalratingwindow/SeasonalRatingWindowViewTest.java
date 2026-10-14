package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalRatingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        SeasonalRatingWindowView view = SeasonalRatingWindowViews.toSeasonalRatingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalRatingWindowViews.toSeasonalRatingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
