package com.acme.finance.regreport.template.window;

import com.acme.finance.regreport.statutoryreturn.estimate.GlobalStatutoryReturnMetricPolicies;
import com.acme.finance.regreport.statutoryreturn.estimate.StatutoryReturnEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedTemplateDigestFromEstimateBridge {
    private WeightedTemplateDigestFromEstimateBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnEstimatesForDigest(List<StatutoryReturnEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedTemplateDigest> deriveWeightedTemplateDigestsFromEstimate(List<StatutoryReturnEstimate> items) {
        List<WeightedTemplateDigest> out = new ArrayList<>();
        for (StatutoryReturnEstimate item : items) {
            WeightedTemplateDigest derived = WeightedTemplateDigests.newWeightedTemplateDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeWeightedTemplateDigest(WeightedTemplateDigest item) {
        return GlobalStatutoryReturnMetricPolicies.normalizeGlobalStatutoryReturnMetricCode(item.getCode());
    }
}
