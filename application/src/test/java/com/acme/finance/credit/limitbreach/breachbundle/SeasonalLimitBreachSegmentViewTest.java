package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("code-672", "label-872");
        SeasonalLimitBreachSegmentView view = SeasonalLimitBreachSegmentViews.toSeasonalLimitBreachSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalLimitBreachSegmentViews.toSeasonalLimitBreachSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
