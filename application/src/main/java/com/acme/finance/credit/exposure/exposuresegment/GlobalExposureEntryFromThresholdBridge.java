package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.credit.collateral.threshold.PendingCollateralThreshold;
import com.acme.finance.credit.collateral.threshold.PendingCollateralThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalExposureEntryFromThresholdBridge {
    private GlobalExposureEntryFromThresholdBridge() {}

    public static Map<String, Double> summarizePendingCollateralThresholdsForEntry(List<PendingCollateralThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCollateralThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalExposureEntry> deriveGlobalExposureEntriesFromThreshold(List<PendingCollateralThreshold> items) {
        List<GlobalExposureEntry> out = new ArrayList<>();
        for (PendingCollateralThreshold item : items) {
            GlobalExposureEntry derived = GlobalExposureEntries.newGlobalExposureEntry(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignGlobalExposureEntry(GlobalExposureEntry item) {
        return PendingCollateralThresholdPolicies.pendingCollateralThresholdBucket(item.weightedExposure());
    }
}
