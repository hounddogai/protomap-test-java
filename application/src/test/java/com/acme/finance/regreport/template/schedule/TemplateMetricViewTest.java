package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        TemplateMetricView view = TemplateMetricViews.toTemplateMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateMetricViews.toTemplateMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
