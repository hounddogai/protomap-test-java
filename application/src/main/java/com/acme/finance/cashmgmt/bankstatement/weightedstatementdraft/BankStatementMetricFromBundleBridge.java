package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.cashmgmt.sweep.bundle.SweepBundle;
import com.acme.finance.cashmgmt.sweep.bundle.TieredSweepForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementMetricFromBundleBridge {
    private BankStatementMetricFromBundleBridge() {}

    public static Map<String, Double> summarizeSweepBundlesForMetric(List<SweepBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementMetric> deriveBankStatementMetricsFromBundle(List<SweepBundle> items) {
        List<BankStatementMetric> out = new ArrayList<>();
        for (SweepBundle item : items) {
            BankStatementMetric derived = BankStatementMetrics.newBankStatementMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeBankStatementMetric(BankStatementMetric item) {
        return TieredSweepForecastPolicies.tieredSweepForecastWeight(3, true);
    }
}
