package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        AdaptiveTemplateEstimateView view = AdaptiveTemplateEstimateViews.toAdaptiveTemplateEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveTemplateEstimateViews.toAdaptiveTemplateEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
