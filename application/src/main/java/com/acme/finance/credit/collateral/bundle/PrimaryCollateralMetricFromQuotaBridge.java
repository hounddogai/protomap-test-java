package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.credit.creditline.quota.ManualCreditLineScorePolicies;
import com.acme.finance.credit.creditline.quota.PendingCreditLineQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryCollateralMetricFromQuotaBridge {
    private PrimaryCollateralMetricFromQuotaBridge() {}

    public static Map<String, Double> summarizePendingCreditLineQuotasForMetric(List<PendingCreditLineQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCreditLineQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryCollateralMetric> derivePrimaryCollateralMetricsFromQuota(List<PendingCreditLineQuota> items) {
        List<PrimaryCollateralMetric> out = new ArrayList<>();
        for (PendingCreditLineQuota item : items) {
            PrimaryCollateralMetric derived = PrimaryCollateralMetrics.newPrimaryCollateralMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignPrimaryCollateralMetric(PrimaryCollateralMetric item) {
        return ManualCreditLineScorePolicies.manualCreditLineScoreBucket(item.netLoad());
    }
}
