package com.acme.finance.investor.distribution.review;

import com.acme.finance.investor.capitalcall.forecast.CapitalCallMetricPolicies;
import com.acme.finance.investor.capitalcall.forecast.CapitalCallOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionLedgerFromOverrideBridge {
    private DistributionLedgerFromOverrideBridge() {}

    public static Map<String, Double> summarizeCapitalCallOverridesForLedger(List<CapitalCallOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionLedger> deriveDistributionLedgersFromOverride(List<CapitalCallOverride> items) {
        List<DistributionLedger> out = new ArrayList<>();
        for (CapitalCallOverride item : items) {
            DistributionLedger derived = DistributionLedgers.newDistributionLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchDistributionLedger(DistributionLedger item) {
        return CapitalCallMetricPolicies.capitalCallMetricBucket(item.adjustedValue());
    }
}
