package com.acme.finance.credit.covenant.notice;

import com.acme.finance.credit.collateral.bundle.BatchedCollateralBundlePolicies;
import com.acme.finance.credit.collateral.bundle.PrimaryCollateralMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCovenantNoticeFromMetricBridge {
    private SeasonalCovenantNoticeFromMetricBridge() {}

    public static Map<String, Double> summarizePrimaryCollateralMetricsForNotice(List<PrimaryCollateralMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCollateralMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCovenantNotice> deriveSeasonalCovenantNoticesFromMetric(List<PrimaryCollateralMetric> items) {
        List<SeasonalCovenantNotice> out = new ArrayList<>();
        for (PrimaryCollateralMetric item : items) {
            SeasonalCovenantNotice derived = SeasonalCovenantNotices.newSeasonalCovenantNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateSeasonalCovenantNotice(SeasonalCovenantNotice item) {
        return BatchedCollateralBundlePolicies.batchedCollateralBundleBucket(item.effectiveTotal());
    }
}
