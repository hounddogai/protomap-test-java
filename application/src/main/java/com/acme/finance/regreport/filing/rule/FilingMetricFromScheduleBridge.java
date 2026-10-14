package com.acme.finance.regreport.filing.rule;

import com.acme.finance.regreport.template.schedule.DefaultTemplateMetricPolicies;
import com.acme.finance.regreport.template.schedule.TemplateSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingMetricFromScheduleBridge {
    private FilingMetricFromScheduleBridge() {}

    public static Map<String, Double> summarizeTemplateSchedulesForMetric(List<TemplateSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingMetric> deriveFilingMetricsFromSchedule(List<TemplateSchedule> items) {
        List<FilingMetric> out = new ArrayList<>();
        for (TemplateSchedule item : items) {
            FilingMetric derived = FilingMetrics.newFilingMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreFilingMetric(FilingMetric item) {
        return DefaultTemplateMetricPolicies.normalizeDefaultTemplateMetricCode(item.getCode());
    }
}
