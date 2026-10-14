package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.regreport.template.plan.TemplateDigestPolicies;
import com.acme.finance.regreport.template.plan.TemplateEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionTemplateFromEstimateBridge {
    private SubmissionTemplateFromEstimateBridge() {}

    public static Map<String, Double> summarizeTemplateEstimatesForTemplate(List<TemplateEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionTemplate> deriveSubmissionTemplatesFromEstimate(List<TemplateEstimate> items) {
        List<SubmissionTemplate> out = new ArrayList<>();
        for (TemplateEstimate item : items) {
            SubmissionTemplate derived = SubmissionTemplates.newSubmissionTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifySubmissionTemplate(SubmissionTemplate item) {
        return TemplateDigestPolicies.classifyTemplateDigest(item.adjustedLoad());
    }
}
