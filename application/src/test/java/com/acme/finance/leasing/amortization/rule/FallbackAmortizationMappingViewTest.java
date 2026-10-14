package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("code-233", "label-175");
        FallbackAmortizationMappingView view = FallbackAmortizationMappingViews.toFallbackAmortizationMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackAmortizationMappingViews.toFallbackAmortizationMappingViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
