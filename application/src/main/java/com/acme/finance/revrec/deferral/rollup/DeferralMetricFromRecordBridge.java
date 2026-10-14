package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.revrec.contract.ledger.AdaptiveContractRecord;
import com.acme.finance.revrec.contract.ledger.PrimaryContractRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralMetricFromRecordBridge {
    private DeferralMetricFromRecordBridge() {}

    public static Map<String, Double> summarizeAdaptiveContractRecordsForMetric(List<AdaptiveContractRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveContractRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralMetric> deriveDeferralMetricsFromRecord(List<AdaptiveContractRecord> items) {
        List<DeferralMetric> out = new ArrayList<>();
        for (AdaptiveContractRecord item : items) {
            DeferralMetric derived = DeferralMetrics.newDeferralMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveDeferralMetric(DeferralMetric item) {
        return PrimaryContractRequestPolicies.normalizePrimaryContractRequestCode(item.getCode());
    }
}
