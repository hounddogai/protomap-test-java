package com.acme.finance.regreport.template.schedule;

import com.acme.finance.regreport.validation.target.ValidationDraft;
import com.acme.finance.regreport.validation.target.ValidationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultTemplateMetricFromDraftBridge {
    private DefaultTemplateMetricFromDraftBridge() {}

    public static Map<String, Double> summarizeValidationDraftsForMetric(List<ValidationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultTemplateMetric> deriveDefaultTemplateMetricsFromDraft(List<ValidationDraft> items) {
        List<DefaultTemplateMetric> out = new ArrayList<>();
        for (ValidationDraft item : items) {
            DefaultTemplateMetric derived = DefaultTemplateMetrics.newDefaultTemplateMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeDefaultTemplateMetric(DefaultTemplateMetric item) {
        return ValidationVariancePolicies.validationVarianceBucket(item.adjustedLoad());
    }
}
