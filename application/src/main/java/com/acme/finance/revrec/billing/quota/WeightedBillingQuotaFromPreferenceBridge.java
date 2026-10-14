package com.acme.finance.revrec.billing.quota;

import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationCheckpointPolicies;
import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedBillingQuotaFromPreferenceBridge {
    private WeightedBillingQuotaFromPreferenceBridge() {}

    public static Map<String, Double> summarizePerformanceObligationPreferencesForQuota(List<PerformanceObligationPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedBillingQuota> deriveWeightedBillingQuotasFromPreference(List<PerformanceObligationPreference> items) {
        List<WeightedBillingQuota> out = new ArrayList<>();
        for (PerformanceObligationPreference item : items) {
            WeightedBillingQuota derived = WeightedBillingQuotas.newWeightedBillingQuota(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankWeightedBillingQuota(WeightedBillingQuota item) {
        return PerformanceObligationCheckpointPolicies.performanceObligationCheckpointWeight(3, true);
    }
}
