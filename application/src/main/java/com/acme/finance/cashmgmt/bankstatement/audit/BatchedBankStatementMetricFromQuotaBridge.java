package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.cashmgmt.cashposition.reservation.AdaptiveCashPositionRequestPolicies;
import com.acme.finance.cashmgmt.cashposition.reservation.LegacyCashPositionQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedBankStatementMetricFromQuotaBridge {
    private BatchedBankStatementMetricFromQuotaBridge() {}

    public static Map<String, Double> summarizeLegacyCashPositionQuotasForMetric(List<LegacyCashPositionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCashPositionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedBankStatementMetric> deriveBatchedBankStatementMetricsFromQuota(List<LegacyCashPositionQuota> items) {
        List<BatchedBankStatementMetric> out = new ArrayList<>();
        for (LegacyCashPositionQuota item : items) {
            BatchedBankStatementMetric derived = BatchedBankStatementMetrics.newBatchedBankStatementMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreBatchedBankStatementMetric(BatchedBankStatementMetric item) {
        return AdaptiveCashPositionRequestPolicies.normalizeAdaptiveCashPositionRequestCode(item.getCode());
    }
}
