package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictDistributionSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        StrictDistributionSummaryView view = StrictDistributionSummaryViews.toStrictDistributionSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictDistributionSummaryViews.toStrictDistributionSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
