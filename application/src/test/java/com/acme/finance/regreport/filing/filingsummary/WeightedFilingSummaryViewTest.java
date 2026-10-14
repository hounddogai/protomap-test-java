package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedFilingSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedFilingSummary item = WeightedFilingSummaries.newWeightedFilingSummary("code-457", "title-505");
        WeightedFilingSummaryView view = WeightedFilingSummaryViews.toWeightedFilingSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedFilingSummaryViews.toWeightedFilingSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
