package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.cashmgmt.pool.metric.PoolMetric;
import com.acme.finance.cashmgmt.pool.metric.PoolMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedBankStatementDigestFromMetricBridge {
    private CappedBankStatementDigestFromMetricBridge() {}

    public static Map<String, Double> summarizePoolMetricsForDigest(List<PoolMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedBankStatementDigest> deriveCappedBankStatementDigestsFromMetric(List<PoolMetric> items) {
        List<CappedBankStatementDigest> out = new ArrayList<>();
        for (PoolMetric item : items) {
            CappedBankStatementDigest derived = CappedBankStatementDigests.newCappedBankStatementDigest(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreCappedBankStatementDigest(CappedBankStatementDigest item) {
        return PoolMetricPolicies.poolMetricWeight(7, true);
    }
}
