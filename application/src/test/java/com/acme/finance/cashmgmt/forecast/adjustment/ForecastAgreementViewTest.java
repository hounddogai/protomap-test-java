package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        ForecastAgreementView view = ForecastAgreementViews.toForecastAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastAgreementViews.toForecastAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
