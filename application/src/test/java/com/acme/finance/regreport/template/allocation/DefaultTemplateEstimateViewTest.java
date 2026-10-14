package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        DefaultTemplateEstimateView view = DefaultTemplateEstimateViews.toDefaultTemplateEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTemplateEstimateViews.toDefaultTemplateEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
