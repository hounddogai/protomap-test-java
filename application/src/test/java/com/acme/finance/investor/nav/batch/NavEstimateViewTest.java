package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavEstimate item = NavEstimates.newNavEstimate("code-603", "name-306");
        NavEstimateView view = NavEstimateViews.toNavEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavEstimateViews.toNavEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
