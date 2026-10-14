package com.acme.finance.credit.exposure.entry;

import com.acme.finance.credit.collateral.collateralthreshold.FallbackCollateralThreshold;
import com.acme.finance.credit.collateral.collateralthreshold.LegacyCollateralEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveExposureEntryFromThresholdBridge {
    private AdaptiveExposureEntryFromThresholdBridge() {}

    public static Map<String, Double> summarizeFallbackCollateralThresholdsForEntry(List<FallbackCollateralThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCollateralThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveExposureEntry> deriveAdaptiveExposureEntriesFromThreshold(List<FallbackCollateralThreshold> items) {
        List<AdaptiveExposureEntry> out = new ArrayList<>();
        for (FallbackCollateralThreshold item : items) {
            AdaptiveExposureEntry derived = AdaptiveExposureEntries.newAdaptiveExposureEntry(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankAdaptiveExposureEntry(AdaptiveExposureEntry item) {
        return LegacyCollateralEntryPolicies.classifyLegacyCollateralEntry(item.projectedTotal());
    }
}
