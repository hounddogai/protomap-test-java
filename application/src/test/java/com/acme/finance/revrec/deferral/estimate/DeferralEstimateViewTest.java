package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("code-542", "title-134");
        DeferralEstimateView view = DeferralEstimateViews.toDeferralEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralEstimateViews.toDeferralEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
