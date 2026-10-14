package com.acme.finance.regreport.submission.metric;

import com.acme.finance.regreport.template.item.TemplateManifest;
import com.acme.finance.regreport.template.item.TemplateManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionMetricFromManifestBridge {
    private SubmissionMetricFromManifestBridge() {}

    public static Map<String, Double> summarizeTemplateManifestsForMetric(List<TemplateManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionMetric> deriveSubmissionMetricsFromManifest(List<TemplateManifest> items) {
        List<SubmissionMetric> out = new ArrayList<>();
        for (TemplateManifest item : items) {
            SubmissionMetric derived = SubmissionMetrics.newSubmissionMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateSubmissionMetric(SubmissionMetric item) {
        return TemplateManifestPolicies.templateManifestWeight(7, true);
    }
}
