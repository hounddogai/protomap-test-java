package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRatingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        PrimaryRatingWindowView view = PrimaryRatingWindowViews.toPrimaryRatingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRatingWindowViews.toPrimaryRatingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
