package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        PendingCapitalCallEstimateView view = PendingCapitalCallEstimateViews.toPendingCapitalCallEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingCapitalCallEstimateViews.toPendingCapitalCallEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
