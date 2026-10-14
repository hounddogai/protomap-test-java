package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAmortizationProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAmortizationProfile item = RegionalAmortizationProfiles.newRegionalAmortizationProfile("code-733", "name-553");
        RegionalAmortizationProfileView view = RegionalAmortizationProfileViews.toRegionalAmortizationProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAmortizationProfileViews.toRegionalAmortizationProfileViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
