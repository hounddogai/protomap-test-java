package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        RollingCapitalCallEstimateView view = RollingCapitalCallEstimateViews.toRollingCapitalCallEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingCapitalCallEstimateViews.toRollingCapitalCallEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
