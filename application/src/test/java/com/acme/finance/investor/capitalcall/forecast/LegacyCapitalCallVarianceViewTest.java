package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        LegacyCapitalCallVarianceView view = LegacyCapitalCallVarianceViews.toLegacyCapitalCallVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCapitalCallVarianceViews.toLegacyCapitalCallVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
