package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionWindow item = DistributionWindows.newDistributionWindow("code-718", "title-639");
        DistributionWindowView view = DistributionWindowViews.toDistributionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionWindowViews.toDistributionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
