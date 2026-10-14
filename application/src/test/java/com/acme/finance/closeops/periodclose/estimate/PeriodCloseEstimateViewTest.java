package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        PeriodCloseEstimateView view = PeriodCloseEstimateViews.toPeriodCloseEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseEstimateViews.toPeriodCloseEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
