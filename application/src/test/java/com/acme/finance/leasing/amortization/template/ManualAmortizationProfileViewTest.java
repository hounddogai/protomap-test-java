package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualAmortizationProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("code-790", "label-531");
        ManualAmortizationProfileView view = ManualAmortizationProfileViews.toManualAmortizationProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualAmortizationProfileViews.toManualAmortizationProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
