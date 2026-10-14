package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.credit.limitbreach.digest.LegacyLimitBreachSlot;
import com.acme.finance.credit.limitbreach.digest.LimitBreachDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralThresholdFromSlotBridge {
    private CollateralThresholdFromSlotBridge() {}

    public static Map<String, Double> summarizeLegacyLimitBreachSlotsForThreshold(List<LegacyLimitBreachSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyLimitBreachSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralThreshold> deriveCollateralThresholdsFromSlot(List<LegacyLimitBreachSlot> items) {
        List<CollateralThreshold> out = new ArrayList<>();
        for (LegacyLimitBreachSlot item : items) {
            CollateralThreshold derived = CollateralThresholds.newCollateralThreshold(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeCollateralThreshold(CollateralThreshold item) {
        return LimitBreachDigestPolicies.classifyLimitBreachDigest(item.measuredValue());
    }
}
