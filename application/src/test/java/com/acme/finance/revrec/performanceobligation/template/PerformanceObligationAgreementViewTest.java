package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("code-253", "label-564");
        PerformanceObligationAgreementView view = PerformanceObligationAgreementViews.toPerformanceObligationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationAgreementViews.toPerformanceObligationAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
