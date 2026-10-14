package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.credit.collateral.collateralthreshold.FallbackCollateralThreshold;
import com.acme.finance.credit.collateral.collateralthreshold.LegacyCollateralEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachRecordFromThresholdBridge {
    private LimitBreachRecordFromThresholdBridge() {}

    public static Map<String, Double> summarizeFallbackCollateralThresholdsForRecord(List<FallbackCollateralThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCollateralThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachRecord> deriveLimitBreachRecordsFromThreshold(List<FallbackCollateralThreshold> items) {
        List<LimitBreachRecord> out = new ArrayList<>();
        for (FallbackCollateralThreshold item : items) {
            LimitBreachRecord derived = LimitBreachRecords.newLimitBreachRecord(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyLimitBreachRecord(LimitBreachRecord item) {
        return LegacyCollateralEntryPolicies.classifyLegacyCollateralEntry(item.effectiveVolume());
    }
}
