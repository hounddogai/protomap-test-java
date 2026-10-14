package com.acme.finance.regreport.template.estimate;

import com.acme.finance.regreport.filing.window.GlobalFilingSnapshotPolicies;
import com.acme.finance.regreport.filing.window.ManualFilingWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveTemplateEstimateFromWindowBridge {
    private AdaptiveTemplateEstimateFromWindowBridge() {}

    public static Map<String, Double> summarizeManualFilingWindowsForEstimate(List<ManualFilingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualFilingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveTemplateEstimate> deriveAdaptiveTemplateEstimatesFromWindow(List<ManualFilingWindow> items) {
        List<AdaptiveTemplateEstimate> out = new ArrayList<>();
        for (ManualFilingWindow item : items) {
            AdaptiveTemplateEstimate derived = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAdaptiveTemplateEstimate(AdaptiveTemplateEstimate item) {
        return GlobalFilingSnapshotPolicies.classifyGlobalFilingSnapshot(item.measuredValue());
    }
}
