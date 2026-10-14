package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        AmortizationTierView view = AmortizationTierViews.toAmortizationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationTierViews.toAmortizationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
