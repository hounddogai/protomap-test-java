package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.leasing.rightofuse.snapshot.RightOfUsePlanPolicies;
import com.acme.finance.leasing.rightofuse.snapshot.RightOfUseTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementOverrideFromTargetBridge {
    private RemeasurementOverrideFromTargetBridge() {}

    public static Map<String, Double> summarizeRightOfUseTargetsForOverride(List<RightOfUseTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementOverride> deriveRemeasurementOverridesFromTarget(List<RightOfUseTarget> items) {
        List<RemeasurementOverride> out = new ArrayList<>();
        for (RightOfUseTarget item : items) {
            RemeasurementOverride derived = RemeasurementOverrides.newRemeasurementOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyRemeasurementOverride(RemeasurementOverride item) {
        return RightOfUsePlanPolicies.rightOfUsePlanBucket(item.effectiveVolume());
    }
}
