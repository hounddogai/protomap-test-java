package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingSummary item = RatingSummaries.newRatingSummary("code-372", "label-630");
        RatingSummaryView view = RatingSummaryViews.toRatingSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingSummaryViews.toRatingSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
