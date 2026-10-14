package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundPreference item = FundPreferences.newFundPreference("code-163", "name-792");
        FundPreferenceView view = FundPreferenceViews.toFundPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundPreferenceViews.toFundPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
