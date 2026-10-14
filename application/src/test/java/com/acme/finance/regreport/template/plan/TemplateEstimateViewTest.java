package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("code-738", "label-966");
        TemplateEstimateView view = TemplateEstimateViews.toTemplateEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateEstimateViews.toTemplateEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
