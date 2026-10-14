package com.acme.finance.regreport.template.plan;

import com.acme.finance.regreport.filing.quota.FilingPlan;
import com.acme.finance.regreport.filing.quota.FilingQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateEstimateFromPlanBridge {
    private TemplateEstimateFromPlanBridge() {}

    public static Map<String, Double> summarizeFilingPlansForEstimate(List<FilingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateEstimate> deriveTemplateEstimatesFromPlan(List<FilingPlan> items) {
        List<TemplateEstimate> out = new ArrayList<>();
        for (FilingPlan item : items) {
            TemplateEstimate derived = TemplateEstimates.newTemplateEstimate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleTemplateEstimate(TemplateEstimate item) {
        return FilingQuotaPolicies.normalizeFilingQuotaCode(item.getCode());
    }
}
