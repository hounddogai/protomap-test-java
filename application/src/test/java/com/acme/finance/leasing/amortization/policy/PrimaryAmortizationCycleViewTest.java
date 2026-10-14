package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        PrimaryAmortizationCycleView view = PrimaryAmortizationCycleViews.toPrimaryAmortizationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryAmortizationCycleViews.toPrimaryAmortizationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
