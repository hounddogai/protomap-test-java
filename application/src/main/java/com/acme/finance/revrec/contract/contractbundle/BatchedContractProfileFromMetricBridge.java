package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.revrec.billing.template.BillingMetric;
import com.acme.finance.revrec.billing.template.BillingMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedContractProfileFromMetricBridge {
    private BatchedContractProfileFromMetricBridge() {}

    public static Map<String, Double> summarizeBillingMetricsForProfile(List<BillingMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedContractProfile> deriveBatchedContractProfilesFromMetric(List<BillingMetric> items) {
        List<BatchedContractProfile> out = new ArrayList<>();
        for (BillingMetric item : items) {
            BatchedContractProfile derived = BatchedContractProfiles.newBatchedContractProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileBatchedContractProfile(BatchedContractProfile item) {
        return BillingMetricPolicies.classifyBillingMetric(item.projectedExposure());
    }
}
