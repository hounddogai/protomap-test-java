package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        AmortizationEstimateView view = AmortizationEstimateViews.toAmortizationEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationEstimateViews.toAmortizationEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
