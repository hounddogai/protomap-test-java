package com.acme.finance.revrec.contract.review;

import com.acme.finance.revrec.deferral.rollup.DeferralMetric;
import com.acme.finance.revrec.deferral.rollup.DeferralMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultContractRequestFromMetricBridge {
    private DefaultContractRequestFromMetricBridge() {}

    public static Map<String, Double> summarizeDeferralMetricsForRequest(List<DeferralMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultContractRequest> deriveDefaultContractRequestsFromMetric(List<DeferralMetric> items) {
        List<DefaultContractRequest> out = new ArrayList<>();
        for (DeferralMetric item : items) {
            DefaultContractRequest derived = DefaultContractRequests.newDefaultContractRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planDefaultContractRequest(DefaultContractRequest item) {
        return DeferralMetricPolicies.normalizeDeferralMetricCode(item.getCode());
    }
}
