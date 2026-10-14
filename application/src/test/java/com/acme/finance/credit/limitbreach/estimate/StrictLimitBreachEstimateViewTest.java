package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        StrictLimitBreachEstimateView view = StrictLimitBreachEstimateViews.toStrictLimitBreachEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictLimitBreachEstimateViews.toStrictLimitBreachEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
