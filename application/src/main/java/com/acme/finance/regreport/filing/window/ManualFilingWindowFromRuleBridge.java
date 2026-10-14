package com.acme.finance.regreport.filing.window;

import com.acme.finance.regreport.filing.filingsummary.PendingFilingRule;
import com.acme.finance.regreport.filing.filingsummary.StrictFilingNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualFilingWindowFromRuleBridge {
    private ManualFilingWindowFromRuleBridge() {}

    public static Map<String, Double> summarizePendingFilingRulesForWindow(List<PendingFilingRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingFilingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualFilingWindow> deriveManualFilingWindowsFromRule(List<PendingFilingRule> items) {
        List<ManualFilingWindow> out = new ArrayList<>();
        for (PendingFilingRule item : items) {
            ManualFilingWindow derived = ManualFilingWindows.newManualFilingWindow(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchManualFilingWindow(ManualFilingWindow item) {
        return StrictFilingNoticePolicies.strictFilingNoticeBucket(item.effectiveTotal());
    }
}
