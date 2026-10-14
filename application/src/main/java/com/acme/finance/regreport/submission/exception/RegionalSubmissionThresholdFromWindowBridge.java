package com.acme.finance.regreport.submission.exception;

import com.acme.finance.regreport.filing.window.FilingForecastPolicies;
import com.acme.finance.regreport.filing.window.ManualFilingWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalSubmissionThresholdFromWindowBridge {
    private RegionalSubmissionThresholdFromWindowBridge() {}

    public static Map<String, Double> summarizeManualFilingWindowsForThreshold(List<ManualFilingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualFilingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalSubmissionThreshold> deriveRegionalSubmissionThresholdsFromWindow(List<ManualFilingWindow> items) {
        List<RegionalSubmissionThreshold> out = new ArrayList<>();
        for (ManualFilingWindow item : items) {
            RegionalSubmissionThreshold derived = RegionalSubmissionThresholds.newRegionalSubmissionThreshold(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitRegionalSubmissionThreshold(RegionalSubmissionThreshold item) {
        return FilingForecastPolicies.filingForecastWeight(3, true);
    }
}
