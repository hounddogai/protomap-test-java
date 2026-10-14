package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.credit.creditline.score.CreditLineManifest;
import com.acme.finance.credit.creditline.score.CreditLineTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachEstimateFromManifestBridge {
    private LimitBreachEstimateFromManifestBridge() {}

    public static Map<String, Double> summarizeCreditLineManifestsForEstimate(List<CreditLineManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachEstimate> deriveLimitBreachEstimatesFromManifest(List<CreditLineManifest> items) {
        List<LimitBreachEstimate> out = new ArrayList<>();
        for (CreditLineManifest item : items) {
            LimitBreachEstimate derived = LimitBreachEstimates.newLimitBreachEstimate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveLimitBreachEstimate(LimitBreachEstimate item) {
        return CreditLineTierPolicies.creditLineTierBucket(item.projectedVolume());
    }
}
