package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTemplateMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        DefaultTemplateMetricView view = DefaultTemplateMetricViews.toDefaultTemplateMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTemplateMetricViews.toDefaultTemplateMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
