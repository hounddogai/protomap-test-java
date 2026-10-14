package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.taxops.taxreturn.score.TaxReturnThreshold;
import com.acme.finance.taxops.taxreturn.score.TaxReturnThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionThresholdFromThresholdBridge {
    private ProvisionThresholdFromThresholdBridge() {}

    public static Map<String, Double> summarizeTaxReturnThresholdsForThreshold(List<TaxReturnThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionThreshold> deriveProvisionThresholdsFromThreshold(List<TaxReturnThreshold> items) {
        List<ProvisionThreshold> out = new ArrayList<>();
        for (TaxReturnThreshold item : items) {
            ProvisionThreshold derived = ProvisionThresholds.newProvisionThreshold(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateProvisionThreshold(ProvisionThreshold item) {
        return TaxReturnThresholdPolicies.taxReturnThresholdBucket(item.measuredValue());
    }
}
