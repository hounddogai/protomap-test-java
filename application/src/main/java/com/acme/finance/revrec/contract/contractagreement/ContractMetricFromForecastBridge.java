package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.revrec.billing.billingsegment.BillingForecast;
import com.acme.finance.revrec.billing.billingsegment.WeightedBillingSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractMetricFromForecastBridge {
    private ContractMetricFromForecastBridge() {}

    public static Map<String, Double> summarizeBillingForecastsForMetric(List<BillingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ContractMetric> deriveContractMetricsFromForecast(List<BillingForecast> items) {
        List<ContractMetric> out = new ArrayList<>();
        for (BillingForecast item : items) {
            ContractMetric derived = ContractMetrics.newContractMetric(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateContractMetric(ContractMetric item) {
        return WeightedBillingSegmentPolicies.weightedBillingSegmentBucket(item.projectedVolume());
    }
}
