package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.taxops.provision.recorditem.ProvisionOverride;
import com.acme.finance.taxops.provision.recorditem.ProvisionRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionThresholdFromOverrideBridge {
    private ProvisionThresholdFromOverrideBridge() {}

    public static Map<String, Double> summarizeProvisionOverridesForThreshold(List<ProvisionOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionThreshold> deriveProvisionThresholdsFromOverride(List<ProvisionOverride> items) {
        List<ProvisionThreshold> out = new ArrayList<>();
        for (ProvisionOverride item : items) {
            ProvisionThreshold derived = ProvisionThresholds.newProvisionThreshold(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectProvisionThreshold(ProvisionThreshold item) {
        return ProvisionRecordPolicies.normalizeProvisionRecordCode(item.getCode());
    }
}
