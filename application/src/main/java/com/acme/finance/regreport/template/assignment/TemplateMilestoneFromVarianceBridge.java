package com.acme.finance.regreport.template.assignment;

import com.acme.finance.regreport.filing.variance.FilingPolicyPolicies;
import com.acme.finance.regreport.filing.variance.FilingVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateMilestoneFromVarianceBridge {
    private TemplateMilestoneFromVarianceBridge() {}

    public static Map<String, Double> summarizeFilingVariancesForMilestone(List<FilingVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateMilestone> deriveTemplateMilestonesFromVariance(List<FilingVariance> items) {
        List<TemplateMilestone> out = new ArrayList<>();
        for (FilingVariance item : items) {
            TemplateMilestone derived = TemplateMilestones.newTemplateMilestone(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeTemplateMilestone(TemplateMilestone item) {
        return FilingPolicyPolicies.classifyFilingPolicy(item.adjustedTotal());
    }
}
