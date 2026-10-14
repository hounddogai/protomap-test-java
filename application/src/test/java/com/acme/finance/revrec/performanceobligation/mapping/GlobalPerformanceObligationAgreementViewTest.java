package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("code-519", "label-257");
        GlobalPerformanceObligationAgreementView view = GlobalPerformanceObligationAgreementViews.toGlobalPerformanceObligationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPerformanceObligationAgreementViews.toGlobalPerformanceObligationAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
