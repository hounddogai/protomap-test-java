package com.acme.finance.regreport.template.schedule;

import com.acme.finance.regreport.submission.milestone.SubmissionMilestonePolicies;
import com.acme.finance.regreport.submission.milestone.SubmissionTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateMetricFromTemplateBridge {
    private TemplateMetricFromTemplateBridge() {}

    public static Map<String, Double> summarizeSubmissionTemplatesForMetric(List<SubmissionTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateMetric> deriveTemplateMetricsFromTemplate(List<SubmissionTemplate> items) {
        List<TemplateMetric> out = new ArrayList<>();
        for (SubmissionTemplate item : items) {
            TemplateMetric derived = TemplateMetrics.newTemplateMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateTemplateMetric(TemplateMetric item) {
        return SubmissionMilestonePolicies.submissionMilestoneWeight(3, true);
    }
}
