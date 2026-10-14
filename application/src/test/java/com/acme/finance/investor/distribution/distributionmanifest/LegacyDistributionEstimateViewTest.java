package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        LegacyDistributionEstimateView view = LegacyDistributionEstimateViews.toLegacyDistributionEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyDistributionEstimateViews.toLegacyDistributionEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
