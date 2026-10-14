package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        AmortizationOverrideView view = AmortizationOverrideViews.toAmortizationOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationOverrideViews.toAmortizationOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
