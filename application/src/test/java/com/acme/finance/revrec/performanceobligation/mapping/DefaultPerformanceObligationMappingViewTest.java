package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("code-870", "label-536");
        DefaultPerformanceObligationMappingView view = DefaultPerformanceObligationMappingViews.toDefaultPerformanceObligationMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultPerformanceObligationMappingViews.toDefaultPerformanceObligationMappingViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
